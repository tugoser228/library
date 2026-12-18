package com.example.library.service

import com.example.library.entity.Loan
import com.example.library.entity.LoanStatus

interface LoanService {
    fun findAll(): List<Loan>
    fun findById(id: Long): Loan?
    fun save(loan: Loan): Loan
    fun deleteById(id: Long)
    fun findByUserId(userId: Long): List<Loan>
    fun findByUserIdAndStatus(userId: Long, status: LoanStatus): List<Loan>
    fun findByBookId(bookId: Long): List<Loan>
    fun findByStatus(status: LoanStatus): List<Loan>
    fun findOverdueLoans(): List<Loan>
    fun findActiveLoanByBookAndUser(bookId: Long, userId: Long): Loan?

    fun borrowBook(bookId: Long, userId: Long): Loan
    fun returnBook(loanId: Long): Loan
}