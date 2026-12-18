package com.example.library.controller

import com.example.library.dto.CreateBookDTO
import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import com.example.library.repository.AuthorRepository
import com.example.library.repository.BookRepository
import com.example.library.repository.CategoryRepository
import com.example.library.repository.LoanRepository
import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.security.test.context.support.WithAnonymousUser
import org.springframework.security.test.context.support.WithMockUser
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@WithMockUser(username = "admin", roles = ["USER"])
class BookControllerIntegrationTest {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    @Autowired
    lateinit var bookRepository: BookRepository

    @Autowired
    lateinit var authorRepository: AuthorRepository

    @Autowired
    lateinit var categoryRepository: CategoryRepository

    @Autowired
    lateinit var loanRepository: LoanRepository

    private lateinit var author: Author
    private lateinit var category: Category

    @BeforeEach
    fun setUp() {
        loanRepository.deleteAll()
        bookRepository.deleteAll()
        authorRepository.deleteAll()
        categoryRepository.deleteAll()

        author = authorRepository.save(Author(firstName = "Лев", lastName = "Толстой"))
        category = categoryRepository.save(Category(name = "Художественная литература", description = "Романы"))
    }

    private fun saveBook(title: String = "Война и мир", isbn: String = "978-5-17-123456-7"): Book =
        bookRepository.save(
            Book(
                title = title,
                isbn = isbn,
                publicationDate = LocalDate.of(1869, 1, 1),
                availableCopies = 5,
                author = author,
                category = category
            )
        )

    private fun createDto(title: String? = "Война и мир") = CreateBookDTO(
        title = title,
        isbn = "978-5-17-123456-7",
        publicationDate = LocalDate.of(1869, 1, 1),
        availableCopies = 5,
        authorId = author.id,
        categoryId = category.id
    )

    @Test
    fun `getAllBooks should return empty list`() {
        mockMvc.perform(get("/api/books"))
            .andExpect(status().isOk)
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("\$").isArray)
            .andExpect(jsonPath("\$.length()").value(0))
    }

    @Test
    fun `createBook should return created book`() {
        mockMvc.perform(
            post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createDto()))
        )
            .andExpect(status().isCreated)
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("\$.title").value("Война и мир"))
            .andExpect(jsonPath("\$.isbn").value("978-5-17-123456-7"))
            .andExpect(jsonPath("\$.authorName").value("Лев Толстой"))
    }

    @Test
    fun `createBook with empty title should return bad request`() {
        mockMvc.perform(
            post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createDto(title = "")))
        )
            .andExpect(status().isBadRequest)
    }

    @Test
    fun `getBookById when book exists should return book`() {
        val book = saveBook()

        mockMvc.perform(get("/api/books/{id}", book.id))
            .andExpect(status().isOk)
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("\$.id").value(book.id))
            .andExpect(jsonPath("\$.title").value("Война и мир"))
    }

    @Test
    fun `getBookById when book not exists should return not found`() {
        mockMvc.perform(get("/api/books/999999"))
            .andExpect(status().isNotFound)
    }

    @Test
    fun `searchBooks should return matching books`() {
        saveBook()

        mockMvc.perform(get("/api/books/search").param("title", "война"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("\$.length()").value(1))
            .andExpect(jsonPath("\$[0].title").value("Война и мир"))
    }

    @Test
    fun `updateBook should return updated book`() {
        val book = saveBook()
        val dto = createDto(title = "Война и мир (обновлено)")

        mockMvc.perform(
            put("/api/books/{id}", book.id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("\$.title").value("Война и мир (обновлено)"))
    }

    @Test
    fun `deleteBook should return no content`() {
        val book = saveBook()

        mockMvc.perform(delete("/api/books/{id}", book.id))
            .andExpect(status().isNoContent)
    }

    @Test
    @WithAnonymousUser
    fun `getAllBooks should return 401 when not authenticated`() {
        mockMvc.perform(get("/api/books"))
            .andExpect(status().isUnauthorized)
    }
}