package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme

@Composable
fun DashboardScreen(uiState: DashboardState) {
    Surface(
        modifier = Modifier.fillMaxSize().background(color = MaterialTheme.colorScheme.background)
    ) {
        when (uiState) {
            is DashboardState.Loading -> {
                FullScreenLoadingIndicator(modifier = Modifier.fillMaxSize())
            }

            is DashboardState.Success -> {
                PullRequestList(uiState.pullRequests, modifier = Modifier.fillMaxSize())
            }

            is DashboardState.Error -> {
                DashboardErrorScreen(modifier = Modifier.fillMaxSize(), errorState = uiState)
            }
        }
    }
}

@Preview
@Composable
private fun DashboardScreenLoadingPreview() {
    KmpGitDashboardTheme(darkTheme = true) {
        DashboardScreen(uiState = DashboardState.Loading)
    }
}

@Preview
@Composable
private fun DashboardScreenErrorPreview() {
    val declaringClass = "Some class"
    val methodName = "method()"
    val fileName = "Main.kt"
    val lineNumber = 1
    KmpGitDashboardTheme(darkTheme = true) {
        DashboardScreen(
            uiState = DashboardState.Error(
                title = "Bad credentials",
                message = "401 unauthorized",
                stackTrace = listOf(
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                )
            )
        )
    }
}

@Preview
@Composable
private fun DashboardScreenLoadingLightPreview() {
    KmpGitDashboardTheme(darkTheme = false) {
        DashboardScreen(uiState = DashboardState.Loading)
    }
}

@Preview
@Composable
private fun DashboardScreenErrorLightPreview() {
    val declaringClass = "Some class"
    val methodName = "method()"
    val fileName = "Main.kt"
    val lineNumber = 1
    KmpGitDashboardTheme(darkTheme = false) {
        DashboardScreen(
            uiState = DashboardState.Error(
                title = "Bad credentials",
                message = "401 unauthorized",
                stackTrace = listOf(
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                    StackTraceElement(declaringClass, methodName, fileName, lineNumber),
                )
            )
        )
    }
}
