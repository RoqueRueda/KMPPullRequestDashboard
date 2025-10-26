package com.roque.rueda.kmpgitdashboard.data.remote

import com.roque.rueda.kmpgitdashboard.data.models.PullRequest
import com.roque.rueda.kmpgitdashboard.data.models.Repository
import com.roque.rueda.kmpgitdashboard.data.repository.PullRequestRepository
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.request.get
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class GithubPullRequestRepository(engine: HttpClientEngine) : PullRequestRepository {

    private val client = createHttpClient(engine)

    override suspend fun getPullRequests(user: String): Result<List<PullRequest>> = coroutineScope {
        try {
            val repos = client.get("https://api.github.com/users/$user/repos").body<List<Repository>>()
            val pullRequests = repos.map {
                async {
                    client.get("https://api.github.com/repos/${it.fullName}/pulls").body<List<PullRequest>>()
                }
            }.awaitAll().flatten()
            Result.success(pullRequests)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
