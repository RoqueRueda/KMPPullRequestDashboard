package com.roque.rueda.kmpgitdashboard.data.repository

import kotlin.test.Test
import kotlin.test.assertEquals

class UserRepositoryTest {

    @Test
    fun `when app launches user repository should return a user name`() {
        // Given
        val expected = "SomeUserName"
        val repository: UserRepository = FakeUserRepository()

        // When
        val actual = repository.getUser("SomeUserName")

        // Then
        assertEquals(expected, actual.login)
    }
}