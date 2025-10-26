package com.roque.rueda.kmpgitdashboard.data.remote

import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.request.get
import kotlinx.coroutines.coroutineScope

class GithubUserRepository(engine: HttpClientEngine) : UserRepository {

    private val client = createHttpClient(engine)

    override suspend fun getUser(userName: String): Result<User> = coroutineScope {
        try {
//            val x = client.get(urlString = "https://api.github.com/users/RoqueRueda").body<User>()
            val user = client.get(urlString = "https://api.github.com/users/$userName").body<User>()
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}