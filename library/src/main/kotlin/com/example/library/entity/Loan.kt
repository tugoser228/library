package com.example.library.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "loans")
class Loan(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    var book: Book? = null,

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    var user: User? = null,

    @Column(name = "loan_date", nullable = false)
    var loanDate: LocalDateTime = LocalDateTime.now(),

    @Column(name = "due_date", nullable = false)
    var dueDate: LocalDateTime = LocalDateTime.now().plusDays(14),

    @Column(name = "return_date")
    var returnDate: LocalDateTime? = null,

    @Enumerated(EnumType.STRING)
    var status: LoanStatus = LoanStatus.ACTIVE
)

enum class LoanStatus {
    ACTIVE, RETURNED, OVERDUE
}