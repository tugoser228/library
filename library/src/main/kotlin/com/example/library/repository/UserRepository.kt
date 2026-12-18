
package com.example.library.repository

import com.example.library.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import org.springframework.data.jpa.repository.Query

@Repository
interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
    fun existsByEmail(email: String): Boolean
    fun findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
        firstName: String,
        lastName: String
    ): List<User>
    @Query("SELECT DISTINCT u FROM User u JOIN u.loans l WHERE l.status = 'ACTIVE'")
    fun findUsersWithActiveLoans(): List<User>
}
