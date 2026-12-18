package com.example.library.service

import com.example.library.dto.CreateBookDTO
import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import com.example.library.repository.BookRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.Optional

@Service
@Transactional
class BookServiceImpl(
    private val bookRepository: BookRepository
) : BookService {

    override fun findAll(): List<Book> =
        bookRepository.findAll()

    override fun findById(id: Long): Optional<Book> =
        bookRepository.findById(id)

    override fun save(book: Book): Book =
        bookRepository.save(book)

    override fun deleteById(id: Long) {
        bookRepository.deleteById(id)
    }

    override fun findByTitleContaining(title: String): List<Book> =
        bookRepository.findByTitleContainingIgnoreCase(title)

    override fun findByAuthorId(authorId: Long): List<Book> =
        bookRepository.findByAuthorId(authorId)

    // Книги, у которых остались свободные экземпляры
    override fun findAvailableBooks(): List<Book> =
        bookRepository.findByAvailableCopiesGreaterThan(0)

    override fun findByIsbn(isbn: String): Book? =
        bookRepository.findByIsbn(isbn)

    // Книги с просроченным сроком возврата
    override fun findOverdueBooks(): List<Book> =
        bookRepository.findOverdueBooks()

    // Создаёт книгу из DTO, автор и категория уже найдены контроллером
    override fun createBookWithAuthorAndCategory(dto: CreateBookDTO, author: Author, category: Category): Book =
        save(
            Book(
                title = dto.title!!,
                isbn = dto.isbn!!,
                publicationDate = dto.publicationDate,
                availableCopies = dto.availableCopies!!,
                author = author,
                category = category
            )
        )
}