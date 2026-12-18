package com.example.library.dto

import jakarta.validation.constraints.NotBlank
import java.time.LocalDate

data class AuthorDTO(
    val id: Long? = null,

    @field:NotBlank(message = "Имя обязательно")
    val firstName: String? = null,

    @field:NotBlank(message = "Фамилия обязательна")
    val lastName: String? = null,

    val birthDate: LocalDate? = null,
    val biography: String? = null
)