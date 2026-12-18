package com.example.library.service

import com.example.library.entity.Author
import com.example.library.repository.AuthorRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class AuthorServiceImpl(private val authorRepository: AuthorRepository) : AuthorService {

    override fun save(author: Author): Author = authorRepository.save(author)

    override fun findAll(): List<Author> = authorRepository.findAll()

    override fun findById(id: Long): Author? = authorRepository.findById(id).orElse(null)

    override fun deleteById(id: Long) {
        authorRepository.deleteById(id)
    }

    // Ищет по части имени или фамилии без учёта регистра
    override fun searchByName(query: String): List<Author> =
        authorRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query)

    // Только авторы, у которых есть хотя бы одна книга
    override fun findAuthorsWithBooks(): List<Author> = authorRepository.findAuthorsWithBooks()

    override fun countBooksByAuthorId(authorId: Long): Long = authorRepository.countBooksByAuthorId(authorId)
}