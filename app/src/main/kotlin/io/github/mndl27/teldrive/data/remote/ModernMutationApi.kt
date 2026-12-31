package io.github.mndl27.teldrive.data.remote

import io.github.mndl27.teldrive.data.remote.generated.model.UploadPart
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Manual Retrofit endpoints that need a raw request body (upload parts).
 *
 * The generated `putUploadPart` binds a `java.io.File`, which cannot carry a `content://` stream
 * picked through the system document picker, so the part upload goes through this interface with
 * an OkHttp [RequestBody] carrying exactly one part's bytes.
 */
internal interface ModernMutationApi {
    @PUT("v1/uploads/{uploadId}/parts/{partNo}")
    suspend fun putUploadPart(
        @Path("uploadId") uploadId: String,
        @Path("partNo") partNo: Int,
        @Header("Content-Length") contentLength: Long,
        @Body body: RequestBody,
    ): Response<UploadPart>
}
