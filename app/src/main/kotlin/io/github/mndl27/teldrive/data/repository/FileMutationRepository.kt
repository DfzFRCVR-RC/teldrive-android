package io.github.mndl27.teldrive.data.repository

import io.github.mndl27.teldrive.data.model.AuthResult
import io.github.mndl27.teldrive.data.model.RemoteImportJob
import io.github.mndl27.teldrive.data.model.UploadSessionInfo

/**
 * Write-side capabilities the file screen relies on, independent of the server API family.
 *
 * [ModernMutationRepository] backs Teldrive 2.0.14+ (`Modern`) servers; [LegacyMutationRepository]
 * backs Teldrive 1.8.3 (`Legacy183`) servers, which expose a different upload and management wire
 * contract. Callers pick the implementation from
 * [io.github.mndl27.teldrive.core.storage.ServerApiFamily].
 *
 * Server-side URL imports (`importFromUrl` / `getJob`) exist only on `Modern`; the legacy
 * implementation reports a failure and the view model explains why before calling it.
 */
interface FileMutationRepository {
    suspend fun createUpload(
        parentId: String?,
        name: String,
        sizeBytes: Long,
        mimeType: String?,
        profileGeneration: Long?,
    ): AuthResult<UploadSessionInfo>

    suspend fun uploadPart(
        uploadId: String,
        partNo: Int,
        bytes: ByteArray,
        profileGeneration: Long?,
    ): AuthResult<Unit>

    suspend fun completeUpload(uploadId: String, profileGeneration: Long?): AuthResult<Unit>

    suspend fun importFromUrl(
        destination: String,
        url: String,
        profileGeneration: Long?,
    ): AuthResult<RemoteImportJob>

    suspend fun getJob(jobId: String, profileGeneration: Long?): AuthResult<RemoteImportJob>

    suspend fun renameFile(
        fileId: String,
        name: String,
        profileGeneration: Long?,
    ): AuthResult<Unit>

    /** Moves [fileId] into [parentId]; `null` targets the drive root. */
    suspend fun moveFile(
        fileId: String,
        parentId: String?,
        profileGeneration: Long?,
    ): AuthResult<Unit>

    suspend fun trashFile(fileId: String, profileGeneration: Long?): AuthResult<Unit>
}
