package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
expect fun formatTitle(vararg args: Any): String

@Composable
fun DashboardErrorScreen(modifier: Modifier, errorState: DashboardState.Error) {
    Surface(modifier = modifier.background(color = MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = formatTitle(errorState.title),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp
                ),
                modifier = Modifier.testTag(tag = "error-title")
            )
            Text(
                text = errorState.message,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.testTag(tag = "error-message")
            )
            errorState.stackTrace.forEach {
                Text(text = it.toString())
            }
        }
    }
}

@Preview
@Composable
fun DashboardErrorScreenPreview() {
    KmpGitDashboardTheme(darkTheme = true) {
        val declaringClass = "Some class"
        val methodName = "method()"
        val fileName = "Main.kt"
        val lineNumber = 1

        val errorUiState = DashboardState.Error(
            title = "An unexpected error has occurred.",
            message = "404 the thing doesn't exist anymore",
            stackTrace = listOf(
                StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                StackTraceElement(declaringClass, methodName, fileName, lineNumber),
            )
        )
        DashboardErrorScreen(modifier = Modifier, errorState = errorUiState)
    }
}

