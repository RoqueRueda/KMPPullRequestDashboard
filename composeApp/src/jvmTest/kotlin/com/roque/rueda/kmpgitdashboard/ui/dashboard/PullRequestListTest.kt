package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import org.junit.Rule
import org.junit.Test

class PullRequestListTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `when a list of pull requests is provided they are displayed`() {
        // Given
        val pullRequests = listOf(
            PullRequest(
                id = 1,
                title = "Test PR 1",
                number = 123,
                user = User(login = "User1", avatarUrl = ""),
                htmlUrl = ""
            ),
            PullRequest(
                id = 2,
                title = "Test PR 2",
                number = 456,
                user = User(login = "User2", avatarUrl = ""),
                htmlUrl = ""
            )
        )

        // When
        composeTestRule.setContent {
            PullRequestList(prs = pullRequests, modifier = androidx.compose.ui.Modifier)
        }

        // Then
        composeTestRule.onNodeWithText("Test PR 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Test PR 2").assertIsDisplayed()
    }
}