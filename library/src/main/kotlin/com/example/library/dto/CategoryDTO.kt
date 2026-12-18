package com.example.library.dto

import jakarta.validation.constraints.NotBlank

data class CategoryDTO(
    val id: Long? = null,

    @field:NotBlank(message = "Название категории обязательно")
    val name: String? = null,

    val description: String? = null
)