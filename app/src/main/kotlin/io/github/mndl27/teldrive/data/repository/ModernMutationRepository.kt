package io.github.mndl27.teldrive.data.repository

import io.github.mndl27.teldrive.core.dispatchers.DispatcherProvider
import io.github.mndl27.teldrive.core.network.HostClassifier
import io.github.mndl27.teldrive.core.network.interceptors.CleartextConsentRequiredException
import io.github.mndl27.teldrive.data.model.AuthFailure
import io.github.mndl27.teldrive.data.model.AuthResult
import io.github.mndl27.teldrive.data.model.RemoteImportJob
import io.github.mndl27.teldrive.data.model.UploadSessionInfo
import io.github.mndl27.teldrive.data.remote.ModernMutationApi
import io.github.mndl27.teldrive.data.remote.forProfile
import io.github.mndl27.teldrive.data.remote.generated.api.FilesApi
import io.github.mndl27.teldrive.data.remote.generated.api.JobsApi
import io.github.mndl27.teldrive.data.remote.generated.api.UploadsApi
import io.github.mndl27.teldrive.data.remote.generated.model.FileMoveRequest
import io.github.mndl27.teldrive.data.remote.generated.model.FileUpdateRequest
import io.github.mndl27.teldrive.data.remote.generated.model.NameConflictPolicy
import io.github.mndl27.teldrive.data.remote.generated.model.UploadCreateRequest
import io.github.mndl27.teldrive.data.remote.generated.model.UploadImportRequest
import io.github.mndl27.teldrive.data.remote.generated.model.UploadImportSource
import io.github.mndl27.teldrive.data.remote.generated.model.UploadImportSourceType
import java.io.IOException
import java.security.cert.CertPathValidatorException
import java.time.Instant
import java.util.UUID
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Retrofit

/**
 * Write operations for Teldrive 2.0.14+ (`Modern`): resumable uploads, server-side URL imports and
 * file management (rename / move / trash).
 *
 * Only `Modern` servers expose these endpoints; callers gate on [ServerApiFamily] before invoking
 * any method here. Every call mirrors [ModernFileRepository]'s error mapping so `401` reaching this
 * layer surfaces as a generic network failure (the interceptor already tried a refresh).
 */
class ModernMutationRepository(
    createAuthenticatedRetrofit: () -> Retrofit,
    private val dispatchers: DispatcherProvider,
) : FileMutationRepository {
    private val authenticatedRetrofit = lazy(createAuthenticatedRetrofit)

    /**
     * Retrofit for upload parts with a long read/write window: a part body is a full multi-MB
     * request and the server stores it remotely before it answers.
     */
    private fun uploadRetrofit(profileGeneration: Long?): Retrofit {
        val base = authenticatedRetrofit.value
        val client =
            base.callFactory() as? OkHttpClient ?: return base.forProfile(profileGeneration)
        val patient =
            client
                .newBuilder()
                .readTimeout(UPLOAD_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(UPLOAD_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .callTimeout(0, TimeUnit.MILLISECONDS)
                .build()
        return base.newBuilder().client(patient).build().forProfile(profileGeneration)
    }

    private inline fun <reified T> api(profileGeneration: Long?): T =
        authenticatedRetrofit.value.forProfile(profileGeneration).create(T::class.java)

    override suspend fun createUpload(
        parentId: String?,
        name: String,
        sizeBytes: Long,
        mimeType: String?,
        profileGeneration: Long?,
    ): AuthResult<UploadSessionInfo> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<UploadsApi>(profileGeneration)
                    .createUpload(
                        idempotencyKey = UUID.randomUUID().toString(),
                        uploadCreateRequest =
                            UploadCreateRequest(
                                name = name,
                                propertySize = sizeBytes,
                                modTime = Instant.now().toString(),
                                parentId = parentId,
                                mimeType = mimeType,
                                conflictPolicy = NameConflictPolicy.RENAME,
                                preferredPartSize = PREFERRED_PART_SIZE,
                            ),
                    )
            val body = response.body()
            if (!response.isSuccessful || body == null) {
                response.errorBody()?.close()
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            val partSize = body.partSize.takeIf { it > 0 } ?: DEFAULT_PART_SIZE
            AuthResult.Success(UploadSessionInfo(id = body.id, partSizeBytes = partSize))
        }

    override suspend fun uploadPart(
        uploadId: String,
        partNo: Int,
        bytes: ByteArray,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                uploadRetrofit(profileGeneration)
                    .create(ModernMutationApi::class.java)
                    .putUploadPart(
                        uploadId = uploadId,
                        partNo = partNo,
                        contentLength = bytes.size.toLong(),
                        body = bytes.toRequestBody("application/octet-stream".toMediaType()),
                    )
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    override suspend fun completeUpload(
        uploadId: String,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<UploadsApi>(profileGeneration)
                    .completeUpload(UUID.randomUUID().toString(), uploadId)
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    /** Queues a server-side pull of one HTTP URL into [destination] (folder UUID or drive path). */
    override suspend fun importFromUrl(
        destination: String,
        url: String,
        profileGeneration: Long?,
    ): AuthResult<RemoteImportJob> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<UploadsApi>(profileGeneration)
                    .createUploadImport(
                        UploadImportRequest(
                            destination = destination,
                            sources =
                                listOf(
                                    UploadImportSource(
                                        type = UploadImportSourceType.HTTP,
                                        url = url,
                                    ),
                                ),
                        ),
                    )
            val body = response.body()
            if (!response.isSuccessful || body == null) {
                response.errorBody()?.close()
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(RemoteImportJob(body.id, body.status.value, body.message))
        }

    override suspend fun getJob(
        jobId: String,
        profileGeneration: Long?,
    ): AuthResult<RemoteImportJob> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response = api<JobsApi>(profileGeneration).getJob(jobId)
            val body = response.body()
            if (!response.isSuccessful || body == null) {
                response.errorBody()?.close()
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(RemoteImportJob(body.id, body.status.value, body.message))
        }

    override suspend fun renameFile(
        fileId: String,
        name: String,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<FilesApi>(profileGeneration).updateFile(fileId, FileUpdateRequest(name = name))
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    /** Moves [fileId] into [parentId]; `null` targets the drive root. */
    override suspend fun moveFile(
        fileId: String,
        parentId: String?,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<FilesApi>(profileGeneration)
                    .moveFile(
                        idempotencyKey = UUID.randomUUID().toString(),
                        fileId = fileId,
                        fileMoveRequest =
                            FileMoveRequest(
                                parentId = parentId,
                                conflictPolicy = NameConflictPolicy.RENAME,
                            ),
                    )
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    /** Moves [fileId] to the server trash (recoverable there, not a permanent delete). */
    override suspend fun trashFile(fileId: String, profileGeneration: Long?): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response = api<FilesApi>(profileGeneration).trashFile(fileId)
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    private suspend fun <T> authenticatedCall(
        onFailure: (AuthFailure) -> T,
        call: suspend () -> T,
    ): T =
        withContext(dispatchers.io) {
            val failure =
                try {
                    return@withContext call()
                } catch (_: SerializationException) {
                    AuthFailure.UnexpectedResponse
                } catch (_: SSLException) {
                    tlsFailure()
                } catch (_: CertPathValidatorException) {
                    tlsFailure()
                } catch (_: CleartextConsentRequiredException) {
                    AuthFailure.CleartextConsentRequired
                } catch (_: IOException) {
                    AuthFailure.NetworkError
                }
            currentCoroutineContext().ensureActive()
            onFailure(failure)
        }

    private fun tlsFailure(): AuthFailure.TlsCertificateError {
        val host =
            if (authenticatedRetrofit.isInitialized()) authenticatedRetrofit.value.baseUrl().host
            else null
        return AuthFailure.TlsCertificateError(
            isLocalHost = host != null && HostClassifier.isLocalHost(host),
        )
    }

    private fun httpFailure(status: Int): AuthFailure =
        if (status in 300..399) AuthFailure.BlockedRedirect else AuthFailure.NetworkError

    private companion object {
        const val UPLOAD_TIMEOUT_SECONDS = 600L
        const val PREFERRED_PART_SIZE = 8L * 1024 * 1024
        const val DEFAULT_PART_SIZE = 8L * 1024 * 1024
    }
}
