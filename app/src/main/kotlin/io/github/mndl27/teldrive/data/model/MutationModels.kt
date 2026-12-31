package io.github.mndl27.teldrive.data.model

/**
 * Domain view of a resumable upload session created by `POST /v1/uploads`.
 *
 * Only the fields the upload flow needs are exposed; generated DTOs stay inside `data/`.
 */
data class UploadSessionInfo(
    val id: String,
    val partSizeBytes: Long,
)

/** Domain view of a server-side import job (`POST /v1/uploads/imports`, `GET /v1/jobs/{id}`). */
data class RemoteImportJob(
    val id: String,
    val status: String,
    val message: String? = null,
)
