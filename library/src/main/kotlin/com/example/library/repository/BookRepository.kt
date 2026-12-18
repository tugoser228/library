
package com.example.library.repository

import com.example.library.entity.Book
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface BookRepository : JpaRepository<Book, Long> {

    // Поиск по названию (без учёта регистра)
    fun findByTitleContainingIgnoreCase(title: String): List<Book>

    // Поиск по ISBN
    fun findByIsbn(isbn: String): Book?

    // Поиск по автору
    fun findByAuthorId(authorId: Long): List<Book>

    // Поиск по категории
    fun findByCategoryId(categoryId: Long): List<Book>

    // Поиск книг с доступным количеством экземпляров
    fun findByAvailableCopiesGreaterThan(copies: Int): List<Book>

    // Поиск по названию и фамилии автора
    @Query(
        "SELECT b FROM Book b " +
        "WHERE b.title LIKE %:title% AND b.author.lastName = :authorLastName"
    )
    fun findByTitleAndAuthor(
        @Param("title") title: String,
        @Param("authorLastName") authorLastName: String
    ): List<Book>

    // Поиск книг с просроченным сроком возврата
    @Query(
        "SELECT b FROM Book b JOIN b.loans l " +
        "WHERE l.dueDate < CURRENT_TIMESTAMP AND l.status = 'ACTIVE'"
    )
    fun findOverdueBooks(): List<Book>
}
