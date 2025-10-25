package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.User

class FakeUserRepository : UserRepository {

    override fun getUser(userName: String): User =
        User(
            login = userName,
            avatarUrl = "http://avatar.com"
        )

}