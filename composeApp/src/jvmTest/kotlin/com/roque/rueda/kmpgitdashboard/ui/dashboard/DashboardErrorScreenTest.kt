import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardErrorScreen
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardState
import org.junit.Rule
import org.junit.Test

class DashboardErrorScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `when an error happens error title and error message should be displayed`() {
        // When
        composeTestRule.setContent {
            DashboardErrorScreen(
                errorState = DashboardState.Error(
                    title = "Error title",
                    message = "Error message",
                    stackTrace = listOf()
                ),
                modifier = Modifier
            )
        }

        // Then
        composeTestRule.onNodeWithTag("error-title").assertIsDisplayed()
        composeTestRule.onNodeWithTag("error-message").assertIsDisplayed()
    }
}
