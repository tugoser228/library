
package com.example.library.repository

import com.example.library.entity.Author
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface AuthorRepository : JpaRepository<Author, Long> {

    fun findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
        firstName: String,
        lastName: String
    ): List<Author>

    fun findByLastNameContainingIgnoreCase(lastName: String): List<Author>

    @Query("SELECT DISTINCT a FROM Author a JOIN a.books b")
    fun findAuthorsWithBooks(): List<Author>

    @Query("SELECT COUNT(b) FROM Book b WHERE b.author.id = :authorId")
    fun countBooksByAuthorId(@Param("authorId") authorId: Long): Long
}
