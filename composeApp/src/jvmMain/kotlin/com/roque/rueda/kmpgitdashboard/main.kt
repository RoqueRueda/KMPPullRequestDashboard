package com.roque.rueda.kmpgitdashboard

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.roque.rueda.kmpgitdashboard.di.initKoin
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardScreen
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardViewModel
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme
import kmpgitdashboard.composeapp.generated.resources.Res
import kmpgitdashboard.composeapp.generated.resources.app_name
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

private const val USER_NAME = "RoqueRueda"

fun main() = application {
    initKoin()

    Window(
        onCloseRequest = ::exitApplication,
        title = stringResource(resource = Res.string.app_name),
    ) {
        KmpGitDashboardTheme(darkTheme = true) {
            val viewModel: DashboardViewModel = koinInject()
            val state by viewModel.state.collectAsState()
            LaunchedEffect(Unit) {
                viewModel.getPullRequests(login = USER_NAME)
            }
            DashboardScreen(uiState = state)
        }
    }
}
