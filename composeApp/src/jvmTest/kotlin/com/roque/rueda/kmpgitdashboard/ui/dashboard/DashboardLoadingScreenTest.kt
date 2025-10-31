package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.roque.rueda.kmpgitdashboard.ui.dashboard.FullScreenLoadingIndicator
import org.junit.Rule
import org.junit.Test

class DashboardLoadingScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `when loading screen is shown a progress indicator is displayed`() {
        // When
        composeTestRule.setContent {
            FullScreenLoadingIndicator(modifier = Modifier)
        }

        // Then
        composeTestRule.onNodeWithTag("loading-indicator").assertIsDisplayed()
    }
}