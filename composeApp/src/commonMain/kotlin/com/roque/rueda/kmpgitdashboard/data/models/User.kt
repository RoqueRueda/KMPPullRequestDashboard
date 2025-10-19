package com.roque.rueda.kmpgitdashboard.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val login: String,
    @SerialName("avatar_url") val avatarUrl: String
)
