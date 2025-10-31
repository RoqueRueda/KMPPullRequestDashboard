package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme
import com.roque.rueda.kmpgitdashboard.util.openUrlInBrowser
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
expect fun prListTitle(): String

@Composable
fun PullRequestList(prs: List<PullRequest>, modifier: Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = prListTitle(),
            modifier = Modifier.padding(8.dp),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        )
        LazyColumn(modifier = modifier.fillMaxSize()) {
            items(prs, key = { item -> item.id }) { prs ->
                PullRequestItem(
                    pullRequest = prs,
                    modifier = Modifier.padding(16.dp)
                ) { url -> openUrlInBrowser(url) }
            }
        }

    }
}

@Composable
@Preview
private fun PullRequestListPreview() {
    KmpGitDashboardTheme(darkTheme = true) {
        PullRequestList(
            modifier = Modifier, prs = listOf(
                PullRequest(
                    id = 0,
                    title = "Pull Request",
                    number = 1234,
                    user = User(
                        login = "Some user name",
                        avatarUrl = "avatarUrl"
                    ),
                    htmlUrl = "pullRequestUrl"
                )
            )
        )
    }
}