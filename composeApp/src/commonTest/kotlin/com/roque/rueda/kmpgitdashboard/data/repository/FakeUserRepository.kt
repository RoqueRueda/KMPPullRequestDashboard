package com.roque.rueda.kmpgitdashboard.data.repository

import com.roque.rueda.kmpgitdashboard.data.models.User

class FakeUserRepository : UserRepository {

    override suspend fun getUser(userName: String): Result<User> =
        Result.success(
            value = User(
                login = userName,
                avatarUrl = ""
            )
        )

}