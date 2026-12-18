package com.example.library.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDate

data class CreateBookDTO(
    @field:NotBlank(message = "Название книги обязательно")
    val title: String? = null,

    @field:NotBlank(message = "ISBN обязателен")
    val isbn: String? = null,

    @field:NotNull(message = "Дата публикации обязательна")
    val publicationDate: LocalDate? = null,

    @field:NotNull(message = "Количество копий обязательно")
    @field:Positive(message = "Количество копий должно быть положительным")
    val availableCopies: Int? = null,

    @field:NotNull(message = "ID автора обязателен")
    val authorId: Long? = null,

    @field:NotNull(message = "ID категории обязателен")
    val categoryId: Long? = null
)