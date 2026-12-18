package com.example.library.service

import com.example.library.entity.User
import com.example.library.repository.UserRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.Mockito.verify
import org.mockito.junit.jupiter.MockitoExtension
import org.springframework.security.crypto.password.PasswordEncoder

@ExtendWith(MockitoExtension::class)
class UserServiceTest {

    @Mock
    lateinit var userRepository: UserRepository

    @Mock
    lateinit var passwordEncoder: PasswordEncoder

    @InjectMocks
    lateinit var userService: UserServiceImpl

    private lateinit var testUser: User

    @BeforeEach
    fun setUp() {
        testUser = User(
            id = 1L,
            email = "test@library.com",
            password = "password123",
            firstName = "Тест",
            lastName = "Пользователь"
        )
    }

    @Test
    fun `save new user should encode password`() {
        `when`(passwordEncoder.encode("password123")).thenReturn("encodedPassword")
        `when`(userRepository.save(testUser)).thenReturn(testUser)

        val result = userService.save(testUser)

        verify(passwordEncoder).encode("password123")
        verify(userRepository).save(testUser)
        assertEquals("test@library.com", result.email)
        assertEquals("encodedPassword", result.password)
    }

    @Test
    fun `findByEmail when user exists should return user`() {
        `when`(userRepository.findByEmail("test@library.com")).thenReturn(testUser)

        val result = userService.findByEmail("test@library.com")

        assertNotNull(result)
        assertEquals("test@library.com", result?.email)
        verify(userRepository).findByEmail("test@library.com")
    }

    @Test
    fun `findByEmail when user not exists should return null`() {
        `when`(userRepository.findByEmail("nonexistent@library.com")).thenReturn(null)

        val result = userService.findByEmail("nonexistent@library.com")

        assertNull(result)
        verify(userRepository).findByEmail("nonexistent@library.com")
    }

    @Test
    fun `existsByEmail should delegate to repository`() {
        `when`(userRepository.existsByEmail("test@library.com")).thenReturn(true)

        assertTrue(userService.existsByEmail("test@library.com"))
        verify(userRepository).existsByEmail("test@library.com")
    }
}