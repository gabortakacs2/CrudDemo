package com.example.starterandroidproject

import com.example.starterandroidproject.data.User
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class UserTest {

    @Test
    fun `user data class stores values correctly`() {
        val user = User(name = "Test User", email = "test@example.com")
        assertEquals("Test User", user.name)
        assertEquals("test@example.com", user.email)
    }

    @Test
    fun `mocking user with mockk`() {
        val mockUser = mockk<User>()
        every { mockUser.name } returns "Mocked Name"
        
        assertEquals("Mocked Name", mockUser.name)
    }

    @Test
    fun `coroutine test example`() = runTest {
        val result = 2 + 2
        assertEquals(4, result)
    }
}
