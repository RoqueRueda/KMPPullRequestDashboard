package com.roque.rueda.kmpgitdashboard.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private val GITHUB_TOKEN = getTokenProvider().getToken()

fun createHttpClient(engine: HttpClientEngine) = HttpClient(engine) {
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
            useAlternativeNames = false
        })
    }
    install(Logging) {
        level = LogLevel.ALL
    }
    defaultRequest {
        header(key = HttpHeaders.ContentType, value = ContentType.Application.Json)
        // Adding Token for github request, to avoid reaching api request limit so often
        header(key = "X-Github-Api-Version", value = "2022-11-28")
        header(key = HttpHeaders.Authorization, value = "Bearer $GITHUB_TOKEN")
    }
}
