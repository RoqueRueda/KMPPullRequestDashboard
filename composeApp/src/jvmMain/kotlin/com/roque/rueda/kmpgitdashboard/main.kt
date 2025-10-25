package com.roque.rueda.kmpgitdashboard

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.roque.rueda.kmpgitdashboard.di.initKoin
import com.roque.rueda.kmpgitdashboard.ui.dashboard.DashboardScreen

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Open Pull Requests",
    ) {
        DashboardScreen()
    }
}
