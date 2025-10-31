package com.roque.rueda.kmpgitdashboard.ui.dashboard

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.User

sealed interface DashboardState {
    data object Loading : DashboardState
    data class Success(val user: User, val pullRequests: List<PullRequest>) : DashboardState
    data class Error(
        val title: String,
        val message: String,
        val stackTrace: List<StackTraceElement>
    ) : DashboardState
}
