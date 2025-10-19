package com.roque.rueda.kmpgitdashboard.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PullRequest(
    val id: Long,
    val title: String,
    val number: Int,
    val user: User,
    @SerialName("html_url") val htmlUrl: String
)
