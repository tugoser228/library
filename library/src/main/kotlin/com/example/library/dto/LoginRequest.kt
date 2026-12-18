package com.example.library.dto

import jakarta.validation.constraints.NotBlank

data class LoginRequest(
    @field:NotBlank(message = "Email обязателен")
    val email: String? = null,

    @field:NotBlank(message = "Пароль обязателен")
    val password: String? = null
)