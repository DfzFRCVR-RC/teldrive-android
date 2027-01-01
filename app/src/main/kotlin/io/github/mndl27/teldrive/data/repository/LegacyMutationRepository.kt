package io.github.mndl27.teldrive.data.repository

import io.github.mndl27.teldrive.core.dispatchers.DispatcherProvider
import io.github.mndl27.teldrive.core.network.HostClassifier
import io.github.mndl27.teldrive.core.network.interceptors.CleartextConsentRequiredException
import io.github.mndl27.teldrive.data.model.AuthFailure
import io.github.mndl27.teldrive.data.model.AuthResult
import io.github.mndl27.teldrive.data.model.RemoteImportJob
import io.github.mndl27.teldrive.data.model.UploadSessionInfo
import io.github.mndl27.teldrive.data.remote.LegacyFileCreateRequest
import io.github.mndl27.teldrive.data.remote.LegacyFileDeleteRequest
import io.github.mndl27.teldrive.data.remote.LegacyFileMoveRequest
import io.github.mndl27.teldrive.data.remote.LegacyFileUpdateRequest
import io.github.mndl27.teldrive.data.remote.LegacyMutationApi
import io.github.mndl27.teldrive.data.remote.forProfile
import java.io.IOException
import java.security.cert.CertPathValidatorException
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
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
 * Write operations for Teldrive 1.8.3 (`Legacy183`) servers: chunked uploads, rename, move and
 * trash, implemented against the legacy `/api` contract.
 *
 * Upload flow (one Telegram document per part):
 * 1. [createUpload] mints a client-side upload id and remembers the destination and file name; no
 *    request is sent until the first part arrives.
 * 2. [uploadPart] posts each part's bytes to `POST /api/uploads/{uploadId}` with the file name,
 *    part name, part number and channel hints. The server stores the part and answers with its
 *    stored size, which is accumulated for the final `size` field.
 * 3. [completeUpload] posts the `File` metadata to `POST /api/files` with `uploadId`, letting the
 *    server pick the parts it saved for that upload and clean up the staging rows.
 *
 * The 1.8.3 server has no server-side URL import, so [importFromUrl] and [getJob] always fail; the
 * view model tells the user that this needs a Teldrive 2.x server before ever calling them.
 */
class LegacyMutationRepository(
    createAuthenticatedRetrofit: () -> Retrofit,
    private val dispatchers: DispatcherProvider,
) : FileMutationRepository {
    private val authenticatedRetrofit = lazy(createAuthenticatedRetrofit)
    private val uploads = ConcurrentHashMap<String, LegacyUploadDraft>()

    private class LegacyUploadDraft(
        val parentId: String?,
        val name: String,
        val mimeType: String?,
    ) {
        var totalBytes: Long = 0
    }

    /**
     * Retrofit for upload parts with a long window: a part body is a multi-MB request and the
     * server forwards it to Telegram before it answers.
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
    ): AuthResult<UploadSessionInfo> {
        val uploadId = UUID.randomUUID().toString()
        uploads[uploadId] = LegacyUploadDraft(parentId, name, mimeType)
        return AuthResult.Success(
            UploadSessionInfo(id = uploadId, partSizeBytes = LEGACY_PART_SIZE),
        )
    }

    override suspend fun uploadPart(
        uploadId: String,
        partNo: Int,
        bytes: ByteArray,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val draft =
                uploads[uploadId]
                    ?: return@authenticatedCall AuthResult.Failure(AuthFailure.UnexpectedResponse)
            val response =
                uploadRetrofit(profileGeneration)
                    .create(LegacyMutationApi::class.java)
                    .uploadPart(
                        uploadId = uploadId,
                        contentLength = bytes.size.toLong(),
                        partName = "${draft.name}.part$partNo",
                        fileName = draft.name,
                        partNo = partNo,
                        channelId = 0L,
                        encrypted = false,
                        hashing = false,
                        body = bytes.toRequestBody("application/octet-stream".toMediaType()),
                    )
            val body = response.body()
            if (!response.isSuccessful || body == null) {
                response.errorBody()?.close()
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            draft.totalBytes += if (body.size > 0) body.size else bytes.size.toLong()
            AuthResult.Success(Unit)
        }

    override suspend fun completeUpload(
        uploadId: String,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val draft =
                uploads[uploadId]
                    ?: return@authenticatedCall AuthResult.Failure(AuthFailure.UnexpectedResponse)
            val response =
                api<LegacyMutationApi>(profileGeneration)
                    .createFile(
                        LegacyFileCreateRequest(
                            name = draft.name,
                            type = FILE_TYPE,
                            size = draft.totalBytes,
                            parentId = draft.parentId,
                            path = if (draft.parentId == null) ROOT_PATH else null,
                            mimeType = draft.mimeType?.takeIf { it.isNotBlank() } ?: DEFAULT_MIME,
                            uploadId = uploadId,
                            encrypted = false,
                        ),
                    )
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            uploads.remove(uploadId)
            AuthResult.Success(Unit)
        }

    override suspend fun importFromUrl(
        destination: String,
        url: String,
        profileGeneration: Long?,
    ): AuthResult<RemoteImportJob> = AuthResult.Failure(AuthFailure.UnexpectedResponse)

    override suspend fun getJob(
        jobId: String,
        profileGeneration: Long?,
    ): AuthResult<RemoteImportJob> = AuthResult.Failure(AuthFailure.UnexpectedResponse)

    override suspend fun renameFile(
        fileId: String,
        name: String,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<LegacyMutationApi>(profileGeneration)
                    .updateFile(fileId, LegacyFileUpdateRequest(name = name))
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    override suspend fun moveFile(
        fileId: String,
        parentId: String?,
        profileGeneration: Long?,
    ): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<LegacyMutationApi>(profileGeneration)
                    .moveFiles(
                        LegacyFileMoveRequest(
                            ids = listOf(fileId),
                            destinationParent = parentId?.takeIf { it.isNotBlank() } ?: ROOT_PATH,
                        ),
                    )
            response.errorBody()?.close()
            if (!response.isSuccessful) {
                return@authenticatedCall AuthResult.Failure(httpFailure(response.code()))
            }
            AuthResult.Success(Unit)
        }

    override suspend fun trashFile(fileId: String, profileGeneration: Long?): AuthResult<Unit> =
        authenticatedCall({ AuthResult.Failure(it) }) {
            val response =
                api<LegacyMutationApi>(profileGeneration)
                    .deleteFiles(LegacyFileDeleteRequest(ids = listOf(fileId)))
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

        /**
         * Part size for legacy uploads. The 1.8.3 server turns each part into one Telegram
         * document, so 8 MiB keeps both request memory and Telegram round-trips modest.
         */
        const val LEGACY_PART_SIZE = 8L * 1024 * 1024
        const val ROOT_PATH = "/"
        const val FILE_TYPE = "file"
        const val DEFAULT_MIME = "application/octet-stream"
    }
}
