package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.User

interface UserRepository {
    suspend fun getUser(userName: String): Result<User>
}