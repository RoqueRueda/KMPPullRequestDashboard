package com.roque.rueda.kmpgitdashboard.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val login: String,
    val avatarUrl: String
)
