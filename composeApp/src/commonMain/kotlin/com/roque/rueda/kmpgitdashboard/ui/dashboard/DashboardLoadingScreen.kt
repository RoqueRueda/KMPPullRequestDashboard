package com.roque.rueda.kmpgitdashboard.ui.dashboard

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme

@Composable
fun FullScreenLoadingIndicator(modifier: Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Preview
@Composable
private fun FullScreenLoadingIndicatorPreview() {
    KmpGitDashboardTheme {
        FullScreenLoadingIndicator(modifier = Modifier)
    }
}
