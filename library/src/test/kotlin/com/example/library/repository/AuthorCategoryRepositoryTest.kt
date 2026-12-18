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

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AuthorCategoryRepositoryTest {

    @Autowired
    lateinit var authorRepository: AuthorRepository

    @Autowired
    lateinit var categoryRepository: CategoryRepository

    @Autowired
    lateinit var bookRepository: BookRepository

    private lateinit var author: Author
    private lateinit var category: Category

    @BeforeEach
    fun setUp() {
        author = authorRepository.save(Author(firstName = "Авторимя", lastName = "Авторфамилия"))
        category = categoryRepository.save(Category(name = "Категория для теста авторов"))
        bookRepository.save(Book(title = "Книга автора", isbn = "AUTH-TEST-1", availableCopies = 1, author = author, category = category))
    }

    @Test
    fun `findByLastNameContainingIgnoreCase should return author`() {
        assertTrue(authorRepository.findByLastNameContainingIgnoreCase("АВТОРФАМИЛИЯ").any { it.id == author.id })
    }

    @Test
    fun `search by first or last name should return author`() {
        val result = authorRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase("авторимя", "нет")
        assertTrue(result.any { it.id == author.id })
    }

    @Test
    fun `findAuthorsWithBooks should return author with book`() {
        assertTrue(authorRepository.findAuthorsWithBooks().any { it.id == author.id })
    }

    @Test
    fun `countBooksByAuthorId should return number of books`() {
        assertEquals(1L, authorRepository.countBooksByAuthorId(author.id))
    }

    @Test
    fun `findByName should return category`() {
        val result = categoryRepository.findByName("Категория для теста авторов")
        assertNotNull(result)
        assertEquals(category.id, result?.id)
    }

    @Test
    fun `existsByName should work`() {
        assertTrue(categoryRepository.existsByName("Категория для теста авторов"))
        assertFalse(categoryRepository.existsByName("Нет такой категории"))
    }

    @Test
    fun `findByNameContainingIgnoreCase should ignore case`() {
        assertTrue(categoryRepository.findByNameContainingIgnoreCase("ДЛЯ ТЕСТА АВТОРОВ").any { it.id == category.id })
    }
}