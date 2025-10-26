package com.roque.rueda.kmpgitdashboard.data.remote

import com.roque.rueda.kmpgitdashboard.data.models.User
import com.roque.rueda.kmpgitdashboard.data.repository.UserRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.coroutineScope
import kotlinx.serialization.json.Json

class GithubUserRepository(engine: HttpClientEngine) : UserRepository {

    private val client = HttpClient(engine) {
        install(plugin = ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                useAlternativeNames = false
            })
        }
    }

    override suspend fun getUser(userName: String): Result<User> = coroutineScope {
        try {
            val user = client.get(urlString = "https://api.github.com/users/$userName").body<User>()
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}