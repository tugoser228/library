package com.example.library.dto

import java.time.LocalDateTime

data class UserDTO(
    val id: Long?,
    val email: String,
    val firstName: String,
    val lastName: String,
    val createdAt: LocalDateTime?
)