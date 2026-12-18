package com.example.library.dto

import com.example.library.entity.LoanStatus
import jakarta.validation.constraints.NotNull
import java.time.LocalDateTime

data class LoanDTO(
    val id: Long?,
    val bookId: Long?,
    val bookTitle: String?,
    val userId: Long?,
    val userEmail: String?,
    val loanDate: LocalDateTime,
    val dueDate: LocalDateTime,
    val returnDate: LocalDateTime?,
    val status: LoanStatus
)

data class CreateLoanDTO(
    @field:NotNull(message = "ID книги обязателен")
    val bookId: Long? = null,

    @field:NotNull(message = "ID пользователя обязателен")
    val userId: Long? = null
)