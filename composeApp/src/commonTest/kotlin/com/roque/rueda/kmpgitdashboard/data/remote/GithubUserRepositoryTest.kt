package com.roque.rueda.kmpgitdashboard.data.remote

import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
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

class GithubUserRepositoryTest {

    @Test
    fun `when app launches we will fetch user info`() = runTest {
        // Given
        val expected = User(
            login = "RoqueRueda",
            avatarUrl = ""
        )

        val mockEngine = MockEngine { request ->
            when (request.url.encodedPath) {
                "/users/RoqueRueda" -> {
                    respond(
                        content = ByteReadChannel(text = Json.encodeToString(expected)),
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

        val repository: UserRepository = GithubUserRepository(mockEngine)

        // When
        val actual = repository.getUser("RoqueRueda")

        // Then
        assertTrue(actual = actual.isSuccess)
        assertEquals(expected = expected, actual = actual.getOrNull())
    }
}