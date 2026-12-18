package com.example.library.service

import com.example.library.entity.Author

interface AuthorService {
    fun save(author: Author): Author
    fun findAll(): List<Author>
    fun findById(id: Long): Author?
    fun deleteById(id: Long)

    fun searchByName(query: String): List<Author>
    fun findAuthorsWithBooks(): List<Author>
    fun countBooksByAuthorId(authorId: Long): Long
}