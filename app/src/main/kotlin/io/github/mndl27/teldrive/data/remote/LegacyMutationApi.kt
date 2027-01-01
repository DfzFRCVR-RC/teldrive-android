package io.github.mndl27.teldrive.data.remote

import kotlinx.serialization.Serializable
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Manual Retrofit contract for Teldrive 1.8.3 (`Legacy183`) write operations, relative to the
 * authenticated `/api/` base (same convention as [LegacyFilesApi]).
 *
 * Wire shapes follow the upstream `1.8.3` service handlers:
 * - `PATCH /api/files/{id}` with a `FileUpdate` body renames a file.
 * - `POST /api/files/delete` with `{"ids": [...]}` moves files to the server trash.
 * - `POST /api/files/move` with `{"ids": [...], "destinationParent": "<uuid>|/path"}` moves them.
 * - `POST /api/uploads/{id}?partName=&fileName=&partNo=&channelId=&encrypted=&hashing=` with the
 *   raw part bytes stores one Telegram part; `POST /api/files` with `uploadId` commits the file.
 */
internal interface LegacyMutationApi {

    @PATCH("files/{id}")
    suspend fun updateFile(
        @Path("id") id: String,
        @Body body: LegacyFileUpdateRequest,
    ): Response<ResponseBody>

    @POST("files/delete")
    suspend fun deleteFiles(@Body body: LegacyFileDeleteRequest): Response<ResponseBody>

    @POST("files/move")
    suspend fun moveFiles(@Body body: LegacyFileMoveRequest): Response<ResponseBody>

    @POST("files")
    suspend fun createFile(@Body body: LegacyFileCreateRequest): Response<ResponseBody>

    @POST("uploads/{id}")
    suspend fun uploadPart(
        @Path("id") uploadId: String,
        @Header("Content-Length") contentLength: Long,
        @Query("partName") partName: String,
        @Query("fileName") fileName: String,
        @Query("partNo") partNo: Int,
        @Query("channelId") channelId: Long,
        @Query("encrypted") encrypted: Boolean,
        @Query("hashing") hashing: Boolean,
        @Body body: RequestBody,
    ): Response<LegacyUploadPart>
}

@Serializable
internal data class LegacyFileUpdateRequest(val name: String)

@Serializable
internal data class LegacyFileDeleteRequest(val ids: List<String>)

@Serializable
internal data class LegacyFileMoveRequest(val ids: List<String>, val destinationParent: String)

/**
 * `File` body for `POST /api/files`. `type` is deliberately required (not defaulted) because
 * kotlinx.serialization omits default values and the server rejects a body without it. Either
 * [parentId] or [path] (for the drive root, `/`) must be present.
 */
@Serializable
internal data class LegacyFileCreateRequest(
    val name: String,
    val type: String,
    val size: Long,
    val parentId: String? = null,
    val path: String? = null,
    val mimeType: String? = null,
    val uploadId: String? = null,
    val encrypted: Boolean = false,
)

/** One stored part as answered by `POST /api/uploads/{id}` (`UploadPart` schema). */
@Serializable
internal data class LegacyUploadPart(
    val name: String,
    val partId: Long,
    val partNo: Int,
    val channelId: Long,
    val size: Long,
    val encrypted: Boolean = false,
    val salt: String? = null,
)
