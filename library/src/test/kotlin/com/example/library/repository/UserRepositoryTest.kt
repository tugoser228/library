package com.example.library.repository

import com.example.library.entity.User
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryTest {

    @Autowired
    lateinit var userRepository: UserRepository

    private lateinit var user: User

    @BeforeEach
    fun setUp() {
        user = userRepository.save(
            User(email = "user-repo-test@library.com", password = "x", firstName = "Уникальноеимя", lastName = "Уникальнаяфамилия")
        )
    }

    @Test
    fun `findByEmail should return user`() {
        val result = userRepository.findByEmail("user-repo-test@library.com")
        assertNotNull(result)
        assertEquals(user.id, result?.id)
    }

    @Test
    fun `findByEmail should return null for unknown email`() {
        assertNull(userRepository.findByEmail("nobody@library.com"))
    }

    @Test
    fun `existsByEmail should work`() {
        assertTrue(userRepository.existsByEmail("user-repo-test@library.com"))
        assertFalse(userRepository.existsByEmail("nobody@library.com"))
    }

    @Test
    fun `search by first or last name should ignore case`() {
        val result = userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            "УНИКАЛЬНОЕИМЯ", "нет такого"
        )
        assertTrue(result.any { it.id == user.id })
    }
}