package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.FakePullRequestRepository
import com.roque.rueda.kmpgitdashboard.data.repository.FakeUserRepository
import org.junit.Rule
import kotlin.test.Test

class DashboardScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `when app launches the user name should be displayed on the top`() {
        val fakePullRequests = listOf(
            PullRequest(
                id = 1,
                title = "Test PR",
                number = 1,
                user = User(login = "TestUser", avatarUrl = ""),
                htmlUrl = ""
            )
        )
        val fakeRepository = FakePullRequestRepository(fakePullRequests)
        val userRepository = FakeUserRepository()
        val viewModel = DashboardViewModel(
            pullRequestRepository = fakeRepository,
            userRepository = userRepository
        )

        composeTestRule.setContent {
            DashboardScreen(viewModel = viewModel)
        }

        composeTestRule.onNodeWithText("TestUser").assertIsDisplayed()
    }

    @Test
    fun `whe app launches we should see the user avatar`() {
        // Given
        val fakePullRequest = listOf(
            PullRequest(
                id = 1,
                title = "Test PR",
                number = 1,
                user = User(login = "TestUser", avatarUrl = ""),
                htmlUrl = ""
            )
        )

        val fakeRepository = FakePullRequestRepository(fakePullRequest)
        val userRepository = FakeUserRepository()
        val viewModel = DashboardViewModel(
            pullRequestRepository = fakeRepository,
            userRepository = userRepository
        )

        // When
        composeTestRule.setContent {
            DashboardScreen(viewModel = viewModel)
        }

        // Then
        composeTestRule.onNodeWithText(text = "User: TestUser")
    }
}
