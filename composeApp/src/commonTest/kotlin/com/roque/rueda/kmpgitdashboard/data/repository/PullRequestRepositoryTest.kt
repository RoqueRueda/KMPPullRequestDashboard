package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PullRequestRepositoryTest {

    @Test
    fun `getPullRequests returns success with a list of pull requests`() = runTest {
        // Given
        val expectedPullRequests = listOf(
            PullRequest(
                id = 1,
                title = "Test PR 1",
                number = 101,
                user = User(login = "user1", avatarUrl = "url1"),
                htmlUrl = "html_url1"
            ),
            PullRequest(
                id = 2,
                title = "Test PR 2",
                number = 102,
                user = User(login = "user2", avatarUrl = "url2"),
                htmlUrl = "html_url2"
            )
        )
        val repository: PullRequestRepository = FakePullRequestRepository(expectedPullRequests)

        // When
        val userName = "RoqueRueda"
        val result = repository.getPullRequests(userName)

        // Then
        assertTrue(result.isSuccess)
        assertEquals(expectedPullRequests, result.getOrNull())
    }
}

// A fake implementation for testing purposes
class FakePullRequestRepository(private val expected: List<PullRequest>) :
    PullRequestRepository {
    override suspend fun getPullRequests(user: String): Result<List<PullRequest>> {
        return Result.success(expected)
    }
}
