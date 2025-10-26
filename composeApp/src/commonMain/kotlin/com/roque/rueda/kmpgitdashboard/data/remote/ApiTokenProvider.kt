package com.roque.rueda.kmpgitdashboard.data.remote

expect fun getTokenProvider(): ApiTokenProvider

interface ApiTokenProvider {
    fun getToken(): String
}
