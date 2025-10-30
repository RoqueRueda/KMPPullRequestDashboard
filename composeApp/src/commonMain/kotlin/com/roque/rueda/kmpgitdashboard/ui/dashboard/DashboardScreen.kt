package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme

@Composable
fun DashboardScreen(uiState: DashboardState) {
    when (uiState) {
        is DashboardState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is DashboardState.Success -> {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(uiState.pullRequests) {
                    PullRequestItem(it)
                }
            }
        }

        is DashboardState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = uiState.message)
            }
        }
    }
}

@Preview
@Composable
private fun DashboardScreenLoadingPreview() {
    KmpGitDashboardTheme {
        DashboardScreen(uiState = DashboardState.Loading)
    }
}

@Preview
@Composable
private fun DashboardScreenErrorPreview() {
    KmpGitDashboardTheme {
        DashboardScreen(uiState = DashboardState.Error("401 bad credentials"))
    }
}
