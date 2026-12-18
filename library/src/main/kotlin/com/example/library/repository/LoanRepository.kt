
package com.example.library.repository

import com.example.library.entity.Loan
import com.example.library.entity.LoanStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface LoanRepository : JpaRepository<Loan, Long> {

    fun findByUserId(userId: Long): List<Loan>

    fun findByUserIdAndStatus(userId: Long, status: LoanStatus): List<Loan>

    fun findByBookId(bookId: Long): List<Loan>

    @Query("SELECT l FROM Loan l WHERE l.dueDate < :currentDate AND l.status = 'ACTIVE'")
    fun findOverdueLoans(
        @Param("currentDate") currentDate: LocalDateTime
    ): List<Loan>

    fun findByStatus(status: LoanStatus): List<Loan>

    @Query(
        "SELECT l FROM Loan l WHERE l.book.id = :bookId " +
        "AND l.user.id = :userId AND l.status = 'ACTIVE'"
    )
    fun findActiveLoanByBookAndUser(
        @Param("bookId") bookId: Long,
        @Param("userId") userId: Long
    ): Loan?
}
