package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest

class FakePullRequestRepository(
    private val pullRequests: List<PullRequest>,
    private val shouldFail: Boolean = false,
    private val errorMessage: String = "An error occurred"
) : PullRequestRepository {
    override suspend fun getPullRequests(user: String): Result<List<PullRequest>> {
        return if (shouldFail) {
            Result.failure(Exception(errorMessage))
        } else {
            Result.success(pullRequests)
        }
    }
}
