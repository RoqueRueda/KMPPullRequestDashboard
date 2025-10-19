package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest

interface PullRequestRepository {
    suspend fun getPullRequests(): Result<List<PullRequest>>
}
