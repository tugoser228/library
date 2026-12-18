package com.example.library.service

import com.example.library.dto.CreateBookDTO
import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import java.util.Optional

interface BookService {
    fun findAll(): List<Book>
    fun findById(id: Long): Optional<Book>
    fun save(book: Book): Book
    fun deleteById(id: Long)

    fun findByTitleContaining(title: String): List<Book>
    fun findByAuthorId(authorId: Long): List<Book>

    fun findAvailableBooks(): List<Book>
    fun findByIsbn(isbn: String): Book?
    fun findOverdueBooks(): List<Book>

    fun createBookWithAuthorAndCategory(dto: CreateBookDTO, author: Author, category: Category): Book
}