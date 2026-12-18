package com.example.library.controller

import com.example.library.dto.BookDTO
import com.example.library.dto.CreateBookDTO
import com.example.library.entity.Book
import com.example.library.service.AuthorService
import com.example.library.service.BookService
import com.example.library.service.CategoryService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/books")
class BookController(
    private val bookService: BookService,
    private val authorService: AuthorService,
    private val categoryService: CategoryService
) {

    // Получить все книги
    @GetMapping
    fun getAllBooks(): ResponseEntity<List<BookDTO>> =
        ResponseEntity.ok(bookService.findAll().map { it.toDto() })

    // Получить книгу по ID
    @GetMapping("/{id}")
    fun getBookById(@PathVariable id: Long): ResponseEntity<BookDTO> {
        val book = bookService.findById(id).orElse(null)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(book.toDto())
    }

    // Создать новую книгу
    @PostMapping
    fun createBook(@Valid @RequestBody dto: CreateBookDTO): ResponseEntity<BookDTO> {
        val author = authorService.findById(dto.authorId!!)
            ?: return ResponseEntity.badRequest().build()
        val category = categoryService.findById(dto.categoryId!!)
            ?: return ResponseEntity.badRequest().build()

        val saved = bookService.createBookWithAuthorAndCategory(dto, author, category)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved.toDto())
    }

    // Обновить книгу
    @PutMapping("/{id}")
    fun updateBook(
        @PathVariable id: Long,
        @Valid @RequestBody dto: CreateBookDTO
    ): ResponseEntity<BookDTO> {
        val existing = bookService.findById(id).orElse(null)
            ?: return ResponseEntity.notFound().build()
        val author = authorService.findById(dto.authorId!!)
            ?: return ResponseEntity.badRequest().build()
        val category = categoryService.findById(dto.categoryId!!)
            ?: return ResponseEntity.badRequest().build()

        existing.title = dto.title!!
        existing.isbn = dto.isbn!!
        existing.publicationDate = dto.publicationDate
        existing.availableCopies = dto.availableCopies!!
        existing.author = author
        existing.category = category

        return ResponseEntity.ok(bookService.save(existing).toDto())
    }

    // Удалить книгу
    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Long): ResponseEntity<Void> {
        if (bookService.findById(id).isEmpty) {
            return ResponseEntity.notFound().build()
        }
        bookService.deleteById(id)
        return ResponseEntity.noContent().build()
    }

    // Поиск книг по названию: /api/books/search?title=война
    @GetMapping("/search")
    fun searchBooks(@RequestParam title: String): ResponseEntity<List<BookDTO>> =
        ResponseEntity.ok(bookService.findByTitleContaining(title).map { it.toDto() })

    // Только книги, которые есть в наличии
    @GetMapping("/available")
    fun getAvailableBooks(): ResponseEntity<List<BookDTO>> =
        ResponseEntity.ok(bookService.findAvailableBooks().map { it.toDto() })

    // Преобразование Entity -> DTO
    private fun Book.toDto() = BookDTO(
        id = id,
        title = title,
        isbn = isbn,
        publicationDate = publicationDate,
        availableCopies = availableCopies,
        authorId = author?.id,
        authorName = author?.let { "${it.firstName} ${it.lastName}" },
        categoryId = category?.id,
        categoryName = category?.name
    )
}