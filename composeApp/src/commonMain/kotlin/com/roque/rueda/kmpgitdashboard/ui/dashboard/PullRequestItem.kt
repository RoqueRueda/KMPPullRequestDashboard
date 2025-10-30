package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme

@Composable
fun PullRequestItem(pullRequest: PullRequest) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = pullRequest.title)
        Text(text = pullRequest.user.login)
    }
}

@Preview
@Composable
private fun PullRequestItemPreview() {
    KmpGitDashboardTheme {
        PullRequestItem(pullRequest = PullRequest(
            id = 1,
            title = "Title",
            number = 1,
            user = User(
                login = "Test user",
                avatarUrl = "avatar url"
            ),
            htmlUrl = "url"
        ))
    }
}
