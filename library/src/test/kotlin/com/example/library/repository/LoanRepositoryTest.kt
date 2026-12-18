package com.example.library.repository

import com.example.library.entity.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import java.time.LocalDateTime

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class LoanRepositoryTest {

    @Autowired
    lateinit var loanRepository: LoanRepository

    @Autowired
    lateinit var bookRepository: BookRepository

    @Autowired
    lateinit var userRepository: UserRepository

    private lateinit var book: Book
    private lateinit var user: User
    private lateinit var loan: Loan

    @BeforeEach
    fun setUp() {
        book = bookRepository.save(Book(title = "Книга для выдачи", isbn = "LOAN-TEST-1", availableCopies = 1))
        user = userRepository.save(
            User(email = "loan-repo-test@library.com", password = "x", firstName = "Тест", lastName = "Выдача")
        )
        loan = loanRepository.save(
            Loan(
                book = book,
                user = user,
                dueDate = LocalDateTime.now().minusDays(1),
                status = LoanStatus.ACTIVE
            )
        )
    }

    @Test
    fun `findByUserId should return loans of user`() {
        val result = loanRepository.findByUserId(user.id)
        assertEquals(1, result.size)
        assertEquals(loan.id, result[0].id)
    }

    @Test
    fun `findByBookId should return loans of book`() {
        assertEquals(1, loanRepository.findByBookId(book.id).size)
    }

    @Test
    fun `findByUserIdAndStatus should filter by status`() {
        assertEquals(1, loanRepository.findByUserIdAndStatus(user.id, LoanStatus.ACTIVE).size)
        assertTrue(loanRepository.findByUserIdAndStatus(user.id, LoanStatus.RETURNED).isEmpty())
    }

    @Test
    fun `findByStatus should return active loans`() {
        assertTrue(loanRepository.findByStatus(LoanStatus.ACTIVE).any { it.id == loan.id })
    }

    @Test
    fun `findOverdueLoans should return overdue loan`() {
        val result = loanRepository.findOverdueLoans(LocalDateTime.now())
        assertTrue(result.any { it.id == loan.id })
    }

    @Test
    fun `findActiveLoanByBookAndUser should return active loan`() {
        val result = loanRepository.findActiveLoanByBookAndUser(book.id, user.id)
        assertNotNull(result)
        assertEquals(loan.id, result?.id)
    }

    @Test
    fun `findOverdueBooks should return book with overdue loan`() {
        assertTrue(bookRepository.findOverdueBooks().any { it.id == book.id })
    }

    @Test
    fun `findUsersWithActiveLoans should return user`() {
        assertTrue(userRepository.findUsersWithActiveLoans().any { it.id == user.id })
    }
}