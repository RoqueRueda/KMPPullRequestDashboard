package com.roque.rueda.kmpgitdashboard.data.remote

import java.util.Properties

actual fun getTokenProvider(): ApiTokenProvider = JvmApiTokenProvider

object JvmApiTokenProvider : ApiTokenProvider {
    private val properties = Properties()

    init {
        val stream = JvmApiTokenProvider::class.java.classLoader.getResourceAsStream("config.properties")
        if (stream != null) {
            properties.load(stream)
        }
    }

    override fun getToken(): String {
        return properties.getProperty("GITHUB_API_TOKEN", "")
    }
}
