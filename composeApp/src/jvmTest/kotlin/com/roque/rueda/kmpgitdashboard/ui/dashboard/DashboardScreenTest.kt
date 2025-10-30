package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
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
        val uiState = DashboardState.Success(
            pullRequests = fakePullRequests,
            user = User(login = "TestUser", avatarUrl = "")
        )

        composeTestRule.setContent {
            DashboardScreen(uiState = uiState)
        }

        composeTestRule.onNodeWithText("TestUser").assertIsDisplayed()
    }

    @Test
    fun `when app launches we should see the user avatar and greeting`() {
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
        val uiState = DashboardState.Success(
            pullRequests = fakePullRequest,
            user = User(login = "TestUser", avatarUrl = "")
        )


        // When
        composeTestRule.setContent {
            DashboardScreen(uiState = uiState)
        }

        // Then
        composeTestRule.onNodeWithText(text = "User: TestUser").assertIsDisplayed()
        composeTestRule.onNodeWithText(text = "Test PR").assertIsDisplayed()
        composeTestRule.onNodeWithText(text = "TestUser").assertIsDisplayed()
    }
}
