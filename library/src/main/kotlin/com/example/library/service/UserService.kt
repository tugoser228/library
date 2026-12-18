package com.example.library.service

import com.example.library.entity.User

interface UserService {
    fun findAll(): List<User>
    fun findById(id: Long): User?
    fun save(user: User): User
    fun deleteById(id: Long)
    fun findByEmail(email: String): User?
    fun existsByEmail(email: String): Boolean
    fun searchByName(query: String): List<User>
    fun findUsersWithActiveLoans(): List<User>
}