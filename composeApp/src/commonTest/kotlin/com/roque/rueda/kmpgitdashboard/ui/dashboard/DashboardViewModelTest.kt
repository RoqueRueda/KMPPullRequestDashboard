package com.roque.rueda.kmpgitdashboard.ui.dashboard

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.FakePullRequestRepository
import com.roque.rueda.kmpgitdashboard.data.repository.FakeUserRepository
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@ExperimentalCoroutinesApi
class DashboardViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `getPullRequests updates state to Success when repository returns data`() = runTest {
        // Given
        val expectedPullRequests = listOf(
            PullRequest(
                id = 1,
                title = "Test PR 1",
                number = 101,
                user = User(login = "user1", avatarUrl = "url1"),
                htmlUrl = "html_url1"
            )
        )

        val expectedUser = User(
            login = "RoqueRueda",
            avatarUrl = ""
        )

        val prRepo = FakePullRequestRepository(expectedPullRequests)
        val userRepo = FakeUserRepository()
        val viewModel = DashboardViewModel(pullRequestRepository = prRepo, userRepository = userRepo)

        // When
        viewModel.getPullRequests("RoqueRueda")
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val currentState = viewModel.state.value
        assertTrue(currentState is DashboardState.Success)
        assertEquals(expectedPullRequests, currentState.pullRequests)
        assertEquals(expected = expectedUser, actual = currentState.user)
    }

    @Test
    fun `getPullRequests updates state to Error when repository returns failure`() = runTest {
        // Given
        val errorMessage = "An error occurred"
        val repository = FakePullRequestRepository(
            pullRequests = emptyList(),
            shouldFail = true,
            errorMessage = errorMessage
        )
        val userRepo = FakeUserRepository()
        val viewModel = DashboardViewModel(pullRequestRepository = repository, userRepository = userRepo)

        // When
        viewModel.getPullRequests("roque-rueda")
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val currentState = viewModel.state.value
        assertTrue(currentState is DashboardState.Error)
        assertEquals(errorMessage, currentState.message)
    }
}
