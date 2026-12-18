package com.example.library.repository

import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import java.time.LocalDate

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BookRepositoryTest {

    @Autowired
    lateinit var bookRepository: BookRepository

    @Autowired
    lateinit var authorRepository: AuthorRepository

    @Autowired
    lateinit var categoryRepository: CategoryRepository

    private lateinit var author: Author
    private lateinit var category: Category
    private lateinit var book: Book

    @BeforeEach
    fun setUp() {
        author = authorRepository.save(Author(firstName = "Тест", lastName = "Репозиторий"))
        category = categoryRepository.save(Category(name = "Категория для теста репозитория"))
        book = bookRepository.save(
            Book(
                title = "Репозиторный тест книга",
                isbn = "REPO-TEST-1",
                publicationDate = LocalDate.of(2000, 1, 1),
                availableCopies = 2,
                author = author,
                category = category
            )
        )
    }

    @Test
    fun `findByIsbn should return book`() {
        val result = bookRepository.findByIsbn("REPO-TEST-1")
        assertNotNull(result)
        assertEquals(book.id, result?.id)
    }

    @Test
    fun `findByIsbn should return null for unknown isbn`() {
        assertNull(bookRepository.findByIsbn("NO-SUCH-ISBN"))
    }

    @Test
    fun `findByTitleContainingIgnoreCase should ignore case`() {
        val result = bookRepository.findByTitleContainingIgnoreCase("РЕПОЗИТОРНЫЙ ТЕСТ")
        assertTrue(result.any { it.id == book.id })
    }

    @Test
    fun `findByAuthorId should return books of author`() {
        val result = bookRepository.findByAuthorId(author.id)
        assertEquals(1, result.size)
        assertEquals(book.id, result[0].id)
    }

    @Test
    fun `findByCategoryId should return books of category`() {
        val result = bookRepository.findByCategoryId(category.id)
        assertEquals(1, result.size)
    }

    @Test
    fun `findByAvailableCopiesGreaterThan should return available books`() {
        val result = bookRepository.findByAvailableCopiesGreaterThan(0)
        assertTrue(result.any { it.id == book.id })
    }

    @Test
    fun `findByTitleAndAuthor should return book`() {
        val result = bookRepository.findByTitleAndAuthor("Репозиторный", "Репозиторий")
        assertEquals(1, result.size)
        assertEquals(book.id, result[0].id)
    }
}