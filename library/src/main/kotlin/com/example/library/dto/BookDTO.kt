package com.example.library.dto

import java.time.LocalDate

data class BookDTO(
    val id: Long? = null,
    val title: String,
    val isbn: String,
    val publicationDate: LocalDate? = null,
    val availableCopies: Int,
    val authorId: Long? = null,
    val authorName: String? = null,
    val categoryId: Long? = null,
    val categoryName: String? = null
)