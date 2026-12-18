package com.example.library.service

import com.example.library.dto.CreateBookDTO
import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import com.example.library.repository.BookRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.Mockito.`when`
import org.mockito.Mockito.doNothing
import org.mockito.Mockito.verify
import org.mockito.junit.jupiter.MockitoExtension
import java.time.LocalDate
import java.util.Optional

@ExtendWith(MockitoExtension::class)
class BookServiceTest {

    @Mock
    lateinit var bookRepository: BookRepository

    @InjectMocks
    lateinit var bookService: BookServiceImpl

    private lateinit var testAuthor: Author
    private lateinit var testCategory: Category
    private lateinit var testBook: Book

    @BeforeEach
    fun setUp() {
        testAuthor = Author(id = 1L, firstName = "Лев", lastName = "Толстой")
        testCategory = Category(id = 1L, name = "Художественная литература", description = "Романы")
        testBook = Book(
            id = 1L,
            title = "Война и мир",
            isbn = "978-5-17-123456-7",
            publicationDate = LocalDate.of(1869, 1, 1),
            availableCopies = 5,
            author = testAuthor,
            category = testCategory
        )
    }

    @Test
    fun `findAll should return all books`() {
        `when`(bookRepository.findAll()).thenReturn(listOf(testBook))

        val result = bookService.findAll()

        assertEquals(1, result.size)
        assertEquals("Война и мир", result[0].title)
        verify(bookRepository).findAll()
    }

    @Test
    fun `findById when book exists should return book`() {
        `when`(bookRepository.findById(1L)).thenReturn(Optional.of(testBook))

        val result = bookService.findById(1L)

        assertTrue(result.isPresent)
        assertEquals("Война и мир", result.get().title)
        verify(bookRepository).findById(1L)
    }

    @Test
    fun `findById when book not exists should return empty`() {
        `when`(bookRepository.findById(999L)).thenReturn(Optional.empty())

        val result = bookService.findById(999L)

        assertFalse(result.isPresent)
        verify(bookRepository).findById(999L)
    }

    @Test
    fun `save should return saved book`() {
        `when`(bookRepository.save(testBook)).thenReturn(testBook)

        val result = bookService.save(testBook)

        assertEquals("Война и мир", result.title)
        verify(bookRepository).save(testBook)
    }

    @Test
    fun `deleteById should call repository`() {
        doNothing().`when`(bookRepository).deleteById(1L)

        bookService.deleteById(1L)

        verify(bookRepository).deleteById(1L)
    }

    @Test
    fun `findByTitleContaining should return matching books`() {
        `when`(bookRepository.findByTitleContainingIgnoreCase("война")).thenReturn(listOf(testBook))

        val result = bookService.findByTitleContaining("война")

        assertEquals(1, result.size)
        assertEquals("Война и мир", result[0].title)
        verify(bookRepository).findByTitleContainingIgnoreCase("война")
    }

    @Test
    fun `findByAuthorId should return books by author`() {
        `when`(bookRepository.findByAuthorId(1L)).thenReturn(listOf(testBook))

        val result = bookService.findByAuthorId(1L)

        assertEquals(1, result.size)
        verify(bookRepository).findByAuthorId(1L)
    }

    @Test
    fun `findAvailableBooks should return books with copies`() {
        `when`(bookRepository.findByAvailableCopiesGreaterThan(0)).thenReturn(listOf(testBook))

        val result = bookService.findAvailableBooks()

        assertEquals(1, result.size)
        verify(bookRepository).findByAvailableCopiesGreaterThan(0)
    }

    @Test
    fun `findByIsbn should return book`() {
        `when`(bookRepository.findByIsbn("978-5-17-123456-7")).thenReturn(testBook)

        val result = bookService.findByIsbn("978-5-17-123456-7")

        assertEquals("Война и мир", result?.title)
        verify(bookRepository).findByIsbn("978-5-17-123456-7")
    }

    @Test
    fun `createBookWithAuthorAndCategory should set author and category`() {
        `when`(bookRepository.save(Mockito.any(Book::class.java) ?: testBook))
            .thenAnswer { it.getArgument<Book>(0) }

        val dto = CreateBookDTO(
            title = "Анна Каренина",
            isbn = "978-5-17-000000-0",
            publicationDate = LocalDate.of(1877, 1, 1),
            availableCopies = 3,
            authorId = 1L,
            categoryId = 1L
        )

        val result = bookService.createBookWithAuthorAndCategory(dto, testAuthor, testCategory)

        assertEquals("Анна Каренина", result.title)
        assertEquals(3, result.availableCopies)
        assertEquals(testAuthor, result.author)
        assertEquals(testCategory, result.category)
    }
}