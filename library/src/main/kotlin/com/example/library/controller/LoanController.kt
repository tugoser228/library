package com.example.library.controller

import com.example.library.dto.CreateLoanDTO
import com.example.library.dto.LoanDTO
import com.example.library.entity.Loan
import com.example.library.service.LoanService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/loans")
class LoanController(private val loanService: LoanService) {

    @GetMapping
    fun getAllLoans(): ResponseEntity<List<LoanDTO>> =
        ResponseEntity.ok(loanService.findAll().map { it.toDto() })

    @GetMapping("/{id}")
    fun getLoanById(@PathVariable id: Long): ResponseEntity<LoanDTO> {
        val loan = loanService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(loan.toDto())
    }

    @GetMapping("/user/{userId}")
    fun getLoansByUser(@PathVariable userId: Long): ResponseEntity<List<LoanDTO>> =
        ResponseEntity.ok(loanService.findByUserId(userId).map { it.toDto() })

    @GetMapping("/overdue")
    fun getOverdueLoans(): ResponseEntity<List<LoanDTO>> =
        ResponseEntity.ok(loanService.findOverdueLoans().map { it.toDto() })

    // Выдать книгу
    @PostMapping
    fun borrowBook(@Valid @RequestBody dto: CreateLoanDTO): ResponseEntity<Any> =
        try {
            val loan = loanService.borrowBook(dto.bookId!!, dto.userId!!)
            ResponseEntity.status(HttpStatus.CREATED).body(loan.toDto())
        } catch (e: NoSuchElementException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.message)
        } catch (e: IllegalStateException) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.message)
        }

    // Вернуть книгу
    @PostMapping("/{id}/return")
    fun returnBook(@PathVariable id: Long): ResponseEntity<Any> =
        try {
            ResponseEntity.ok(loanService.returnBook(id).toDto())
        } catch (e: NoSuchElementException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.message)
        } catch (e: IllegalStateException) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.message)
        }

    private fun Loan.toDto() = LoanDTO(
        id = id,
        bookId = book?.id,
        bookTitle = book?.title,
        userId = user?.id,
        userEmail = user?.email,
        loanDate = loanDate,
        dueDate = dueDate,
        returnDate = returnDate,
        status = status
    )
}