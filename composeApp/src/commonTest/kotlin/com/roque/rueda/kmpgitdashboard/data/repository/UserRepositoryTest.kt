package com.roque.rueda.kmpgitdashboard.data.repository

import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UserRepositoryTest {

    @Test
    fun `when app launches user repository should return a user name`() = runTest {
        // Given
        val expected = "SomeUserName"
        val repository: UserRepository = FakeUserRepository()

        // When
        val actual = repository.getUser("SomeUserName")

        // Then
        assertTrue(actual = actual.isSuccess)
        assertEquals(expected, actual.getOrNull()?.login)
    }
}