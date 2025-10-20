package com.roque.rueda.kmpgitdashboard.ui.dashboard

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest

sealed interface DashboardState {
    data object Loading : DashboardState
    data class Success(val pullRequests: List<PullRequest>) : DashboardState
    data class Error(val message: String) : DashboardState
}
