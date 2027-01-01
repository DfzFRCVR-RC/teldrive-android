package io.github.mndl27.teldrive.data.repository

import io.github.mndl27.teldrive.core.network.NetworkConfig.originKey
import io.github.mndl27.teldrive.core.network.interceptors.networkTestContainer
import io.github.mndl27.teldrive.core.storage.Credential
import io.github.mndl27.teldrive.core.storage.ServerApiFamily
import io.github.mndl27.teldrive.core.storage.ServerProfile
import io.github.mndl27.teldrive.data.model.AuthFailure
import io.github.mndl27.teldrive.data.model.AuthResult
import io.github.mndl27.teldrive.data.model.UploadSessionInfo
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.runBlocking
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class LegacyMutationRepositoryTest {
    @get:Rule val temporary = TemporaryFolder()
    private val container by lazy { networkTestContainer(temporary) }
    private val manager
        get() = container.sessionManager

    @Test
    fun renameSendsPatchWithNameBodyAndSessionCookie() = runBlocking {
        MockWebServer().use { server ->
            val generation = saveSignedInServer(server)
            val repository = repository()

            server.enqueue(MockResponse(body = """{"id":"file-1","name":"new.txt"}"""))
            val result = repository.renameFile("file-1", "new.txt", generation)
            assertEquals(AuthResult.Success(Unit), result)
            val request = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("PATCH", request.method)
            assertEquals("/proxy%20path/api/files/file-1", request.url.encodedPath)
            assertEquals("""{"name":"new.txt"}""", request.body?.readUtf8())
            assertEquals("access_token=legacy-tok", request.headers["Cookie"])

            server.enqueue(MockResponse(code = 500))
            assertEquals(
                AuthResult.Failure(AuthFailure.NetworkError),
                repository.renameFile("file-1", "x", generation),
            )
            checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
        }
    }

    @Test
    fun deletePostsIdsArray() = runBlocking {
        MockWebServer().use { server ->
            val generation = saveSignedInServer(server)
            val repository = repository()

            server.enqueue(MockResponse(body = "{}"))
            assertEquals(
                AuthResult.Success(Unit),
                repository.trashFile("file-2", generation),
            )
            val request = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("POST", request.method)
            assertEquals("/proxy%20path/api/files/delete", request.url.encodedPath)
            assertEquals("""{"ids":["file-2"]}""", request.body?.readUtf8())
        }
    }

    @Test
    fun moveUsesFolderIdOrRootPathAsDestinationParent() = runBlocking {
        MockWebServer().use { server ->
            val generation = saveSignedInServer(server)
            val repository = repository()

            server.enqueue(MockResponse(body = "{}"))
            assertEquals(
                AuthResult.Success(Unit),
                repository.moveFile("file-2", "folder-9", generation),
            )
            val nested = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("POST", nested.method)
            assertEquals("/proxy%20path/api/files/move", nested.url.encodedPath)
            assertEquals(
                """{"ids":["file-2"],"destinationParent":"folder-9"}""",
                nested.body?.readUtf8(),
            )

            server.enqueue(MockResponse(body = "{}"))
            assertEquals(
                AuthResult.Success(Unit),
                repository.moveFile("file-2", null, generation),
            )
            val root = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals(
                """{"ids":["file-2"],"destinationParent":"/"}""",
                root.body?.readUtf8(),
            )
        }
    }

    @Test
    fun uploadSendsPartThenCreatesFileWithAccumulatedSize() = runBlocking {
        MockWebServer().use { server ->
            val generation = saveSignedInServer(server)
            val repository = repository()

            val created =
                repository.createUpload("folder-1", "report.txt", 11, "text/plain", generation)
            val session = (created as AuthResult.Success<UploadSessionInfo>).value
            assertTrue(session.partSizeBytes > 0)
            assertEquals(0, server.requestCount)

            val bytes = "hello world".toByteArray()
            server.enqueue(
                MockResponse(
                    body =
                        """{"name":"report.txt.part1","partId":7,"partNo":1,"channelId":123,""" +
                            """"size":11,"encrypted":false}""",
                ),
            )
            assertEquals(
                AuthResult.Success(Unit),
                repository.uploadPart(session.id, 1, bytes, generation),
            )
            val partRequest = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("POST", partRequest.method)
            assertEquals("/proxy%20path/api/uploads/${session.id}", partRequest.url.encodedPath)
            assertEquals("report.txt", partRequest.url.queryParameter("fileName"))
            assertEquals("report.txt.part1", partRequest.url.queryParameter("partName"))
            assertEquals("1", partRequest.url.queryParameter("partNo"))
            assertEquals("0", partRequest.url.queryParameter("channelId"))
            assertEquals("false", partRequest.url.queryParameter("encrypted"))
            assertEquals("false", partRequest.url.queryParameter("hashing"))
            assertEquals("11", partRequest.headers["Content-Length"])
            assertTrue(partRequest.body?.readUtf8() == "hello world")

            server.enqueue(MockResponse(body = """{"id":"new-file"}"""))
            assertEquals(
                AuthResult.Success(Unit),
                repository.completeUpload(session.id, generation),
            )
            val createRequest = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            assertEquals("POST", createRequest.method)
            assertEquals("/proxy%20path/api/files", createRequest.url.encodedPath)
            val body = checkNotNull(createRequest.body?.readUtf8())
            assertTrue(body.contains(""""name":"report.txt""""))
            assertTrue(body.contains(""""type":"file""""))
            assertTrue(body.contains(""""size":11"""))
            assertTrue(body.contains(""""parentId":"folder-1""""))
            assertTrue(body.contains(""""mimeType":"text/plain""""))
            assertTrue(body.contains(""""uploadId":"${session.id}""""))
        }
    }

    @Test
    fun uploadToRootSendsRootPathAndRemoteImportIsUnsupported() = runBlocking {
        MockWebServer().use { server ->
            val generation = saveSignedInServer(server)
            val repository = repository()

            val session =
                (repository.createUpload(null, "a.bin", 3, null, generation)
                        as AuthResult.Success<UploadSessionInfo>)
                    .value
            server.enqueue(
                MockResponse(
                    body =
                        """{"name":"a.bin.part1","partId":1,"partNo":1,"channelId":1,"size":3}""",
                ),
            )
            assertEquals(
                AuthResult.Success(Unit),
                repository.uploadPart(session.id, 1, byteArrayOf(1, 2, 3), generation),
            )
            checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))

            server.enqueue(MockResponse(body = "{}"))
            assertEquals(
                AuthResult.Success(Unit),
                repository.completeUpload(session.id, generation),
            )
            val createRequest = checkNotNull(server.takeRequest(5, TimeUnit.SECONDS))
            val body = checkNotNull(createRequest.body?.readUtf8())
            assertTrue(body.contains(""""path":"/""""))
            assertTrue(!body.contains("parentId"))
            assertTrue(body.contains(""""mimeType":"application/octet-stream""""))

            assertTrue(
                repository.importFromUrl("/", "https://example.com/a", generation)
                    is AuthResult.Failure,
            )
            assertTrue(repository.getJob("job-1", generation) is AuthResult.Failure)
        }
    }

    private fun repository() =
        LegacyMutationRepository(container::createAuthenticatedRetrofit, container.dispatchers)

    private suspend fun saveSignedInServer(server: MockWebServer): Long {
        server.start()
        val profile =
            ServerProfile(
                baseUrl = server.url("/proxy%20path").toString(),
                updatedAtEpochMs = 1,
                apiFamily = ServerApiFamily.Legacy183,
            )
        manager.saveProfile(profile)
        val generation = checkNotNull(manager.requestSnapshot()).profileGeneration
        val profileId = checkNotNull(manager.requestSnapshot().profile).profileId
        assertTrue(
            manager.saveCredential(
                profileId,
                generation,
                Credential.LegacySessionCookie("legacy-tok", server.url("/").originKey()),
            ),
        )
        return generation
    }
}
