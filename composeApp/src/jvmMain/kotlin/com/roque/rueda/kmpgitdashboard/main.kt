package com.roque.rueda.kmpgitdashboard

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.roque.rueda.kmpgitdashboard.di.initKoin
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardScreen
import com.roque.rueda.kmpgitdashboard.ui.theme.KmpGitDashboardTheme

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Open Pull Requests",
    ) {
        KmpGitDashboardTheme(darkTheme = true) {
            DashboardScreen()
        }
    }
}
