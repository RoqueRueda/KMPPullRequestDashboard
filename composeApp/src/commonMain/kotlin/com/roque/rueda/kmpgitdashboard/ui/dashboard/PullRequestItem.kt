package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.onClick
import androidx.compose.material.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme


@Composable
expect fun prTitleLabel(): String

@Composable
expect fun prUserLabel(): String

@Composable
expect fun prUrlLabel(): String

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PullRequestItem(pullRequest: PullRequest, modifier: Modifier, onClick: (url: String) -> Unit) {
    Column(modifier = modifier.background(color = MaterialTheme.colorScheme.background).onClick {
        onClick(pullRequest.htmlUrl)
    }) {
        Row(modifier = Modifier.padding(8.dp)) {
            Text(
                text = prTitleLabel(),
                modifier = Modifier.padding(end = 8.dp).alignByBaseline(),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Light),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = pullRequest.number.toString(),
                modifier = Modifier.padding(horizontal = 8.dp).alignByBaseline(),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = pullRequest.title,
                modifier = Modifier.weight(1f).alignByBaseline(),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Row(modifier = Modifier.padding(8.dp)) {
            Text(
                text = prUserLabel(),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = pullRequest.user.login,
                modifier = Modifier.padding(horizontal = 8.dp).weight(1f),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Row(modifier = Modifier.padding(8.dp)) {
            Text(
                text = prUrlLabel(),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = pullRequest.htmlUrl,
                modifier = Modifier.padding(horizontal = 8.dp).weight(1f),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
        Divider(color = MaterialTheme.colorScheme.primary)
    }
}

@Preview
@Composable
private fun PullRequestItemPreview() {
    val item = PullRequest(
        id = 1,
        title = "Title",
        number = 1,
        user = User(
            login = "Test user",
            avatarUrl = "avatar url"
        ),
        htmlUrl = "url"
    )

    KmpGitDashboardTheme(darkTheme = true) {
        PullRequestItem(
            pullRequest = item,
            modifier = Modifier
        ) { url ->

        }
    }
}

@Preview
@Composable
private fun PullRequestItemLightPreview() {
    val item = PullRequest(
        id = 1,
        title = "Title",
        number = 1,
        user = User(
            login = "Test user",
            avatarUrl = "avatar url"
        ),
        htmlUrl = "url"
    )
    KmpGitDashboardTheme(darkTheme = false) {
        PullRequestItem(
            pullRequest = item,
            modifier = Modifier
        ) { url ->

        }
    }
}
