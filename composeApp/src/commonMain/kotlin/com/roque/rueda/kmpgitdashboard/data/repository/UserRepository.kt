package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.User

interface UserRepository {
    fun getUser(userName: String): User
}