package com.example.library.service

import com.example.library.entity.User
import com.example.library.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : UserService {

    override fun findAll(): List<User> =
        userRepository.findAll()

    override fun findById(id: Long): User? =
        userRepository.findById(id).orElse(null)

    // Пароль шифруется, если он ещё не BCrypt-хеш
    override fun save(user: User): User {
        if (!user.password.startsWith("\$2")) {
            user.password = passwordEncoder.encode(user.password)
        }
        return userRepository.save(user)
    }

    override fun deleteById(id: Long) {
        userRepository.deleteById(id)
    }

    override fun findByEmail(email: String): User? =
        userRepository.findByEmail(email)

    override fun existsByEmail(email: String): Boolean =
        userRepository.existsByEmail(email)

    override fun searchByName(query: String): List<User> =
        userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query)

    override fun findUsersWithActiveLoans(): List<User> =
        userRepository.findUsersWithActiveLoans()
}