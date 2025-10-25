package com.roque.rueda.kmpgitdashboard.data.remote

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.Repository
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.PullRequestRepository
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.utils.io.ByteReadChannel
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue


class GithubPullRequestRepositoryTest {

    private val dummyUser = "roque-rueda"

    @Test
    fun `getPullRequests returns success with a list of pull requests`() = runTest {
        // Given
        val repositories = listOf(
            Repository(
                id = 1,
                name = "repo1",
                fullName = "roque-rueda/repo1",
                htmlUrl = "some-url"
            )
        )
        val expectedPullRequests = listOf(
            PullRequest(
                id = 1,
                title = "Test PR 1",
                number = 101,
                user = User(login = "user1", avatarUrl = "url1"),
                htmlUrl = "html_url1"
            )
        )

        val mockEngine = MockEngine { request ->
            when (request.url.encodedPath) {
                "/users/$dummyUser/repos" -> {
                    respond(
                        content = ByteReadChannel(text = Json.encodeToString(repositories)),
                        status = HttpStatusCode.OK,
                        headers = headersOf(
                            name = HttpHeaders.ContentType,
                            value = "application/json"
                        )
                    )
                }

                "/repos/roque-rueda/repo1/pulls" -> {
                    respond(
                        content = ByteReadChannel(text = Json.encodeToString(expectedPullRequests)),
                        status = HttpStatusCode.OK,
                        headers = headersOf(
                            name = HttpHeaders.ContentType,
                            value = "application/json"
                        )
                    )
                }

                else -> {
                    respond(
                        content = ByteReadChannel(text = ""),
                        status = HttpStatusCode.NotFound
                    )
                }
            }
        }

        val repository: PullRequestRepository = GithubPullRequestRepository(mockEngine)

        // When
        val result = repository.getPullRequests(dummyUser)

        // Then
        assertTrue(actual = result.isSuccess)
        assertEquals(expected = expectedPullRequests, actual = result.getOrNull())
    }

    @Test
    fun `getPullRequests returns failure when the network call fails`() = runTest {
        // Given
        val mockEngine = MockEngine { request ->
            respond(
                content = ByteReadChannel(text = ""),
                status = HttpStatusCode.InternalServerError
            )
        }
        val repository: PullRequestRepository = GithubPullRequestRepository(mockEngine)

        // When
        val result = repository.getPullRequests(dummyUser)

        // Then
        assertTrue(result.isFailure)
    }
}
