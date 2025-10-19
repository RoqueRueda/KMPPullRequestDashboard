package com.roque.rueda.kmpgitdashboard.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Repository(
    val id: Long,
    val name: String,
    val fullName: String
)
