package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import org.koin.compose.koinInject

const val userName = "RoqueRueda"

@Composable
fun DashboardScreen(viewModel: DashboardViewModel = koinInject()) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getPullRequests(login = userName)
    }

    when (val currentState = state) {
        is DashboardState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is DashboardState.Success -> {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(currentState.pullRequests) {
                    PullRequestItem(it)
                }
            }
        }
        is DashboardState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = currentState.message)
            }
        }
    }
}

@Composable
fun PullRequestItem(pullRequest: PullRequest) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = pullRequest.title)
        Text(text = pullRequest.user.login)
    }
}
