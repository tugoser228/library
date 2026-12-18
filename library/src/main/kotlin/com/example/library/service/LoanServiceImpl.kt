package com.example.library.service

import com.example.library.entity.Loan
import com.example.library.entity.LoanStatus
import com.example.library.repository.BookRepository
import com.example.library.repository.LoanRepository
import com.example.library.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
@Transactional
class LoanServiceImpl(
    private val loanRepository: LoanRepository,
    private val bookRepository: BookRepository,
    private val userRepository: UserRepository
) : LoanService {

    override fun findAll(): List<Loan> =
        loanRepository.findAll()

    override fun findById(id: Long): Loan? =
        loanRepository.findById(id).orElse(null)

    override fun save(loan: Loan): Loan =
        loanRepository.save(loan)

    override fun deleteById(id: Long) {
        loanRepository.deleteById(id)
    }

    override fun findByUserId(userId: Long): List<Loan> =
        loanRepository.findByUserId(userId)

    override fun findByUserIdAndStatus(userId: Long, status: LoanStatus): List<Loan> =
        loanRepository.findByUserIdAndStatus(userId, status)

    override fun findByBookId(bookId: Long): List<Loan> =
        loanRepository.findByBookId(bookId)

    override fun findByStatus(status: LoanStatus): List<Loan> =
        loanRepository.findByStatus(status)

    override fun findOverdueLoans(): List<Loan> =
        loanRepository.findOverdueLoans(LocalDateTime.now())

    override fun findActiveLoanByBookAndUser(bookId: Long, userId: Long): Loan? =
        loanRepository.findActiveLoanByBookAndUser(bookId, userId)

    override fun borrowBook(bookId: Long, userId: Long): Loan {
        val book = bookRepository.findById(bookId)
            .orElseThrow { NoSuchElementException("Книга не найдена") }
        val user = userRepository.findById(userId)
            .orElseThrow { NoSuchElementException("Пользователь не найден") }

        if (book.availableCopies <= 0) {
            throw IllegalStateException("Нет свободных экземпляров книги")
        }
        if (loanRepository.findActiveLoanByBookAndUser(bookId, userId) != null) {
            throw IllegalStateException("Пользователь уже взял эту книгу")
        }

        book.availableCopies -= 1
        bookRepository.save(book)
        return loanRepository.save(Loan(book = book, user = user))
    }

    override fun returnBook(loanId: Long): Loan {
        val loan = loanRepository.findById(loanId)
            .orElseThrow { NoSuchElementException("Выдача не найдена") }

        if (loan.status == LoanStatus.RETURNED) {
            throw IllegalStateException("Книга уже возвращена")
        }

        loan.status = LoanStatus.RETURNED
        loan.returnDate = LocalDateTime.now()
        loan.book?.let {
            it.availableCopies += 1
            bookRepository.save(it)
        }
        return loanRepository.save(loan)
    }
}