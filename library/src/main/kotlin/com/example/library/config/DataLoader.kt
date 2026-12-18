package com.example.library.config

import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import com.example.library.entity.User
import com.example.library.repository.AuthorRepository
import com.example.library.repository.BookRepository
import com.example.library.repository.CategoryRepository
import com.example.library.repository.UserRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class DataLoader(
    private val authorRepository: AuthorRepository,
    private val categoryRepository: CategoryRepository,
    private val bookRepository: BookRepository,
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : CommandLineRunner {

    override fun run(vararg args: String?) {
        val fiction = category("Художественная литература", "Романы, повести, рассказы")
        category("Научная литература", "Учебники, научные труды")
        category("История", "Исторические книги")

        val tolstoy = author("Лев", "Толстой", LocalDate.of(1828, 9, 9), "Русский писатель и мыслитель")
        val pushkin = author("Александр", "Пушкин", LocalDate.of(1799, 6, 6), "Русский поэт, драматург и прозаик")

        book("Война и мир", "978-5-17-123456-7", LocalDate.of(1869, 1, 1), 5, tolstoy, fiction)
        book("Евгений Онегин", "978-5-17-123457-4", LocalDate.of(1833, 1, 1), 3, pushkin, fiction)

        user("admin@library.com", "password123", "Администратор", "Системы")
        user("librarian@library.com", "password123", "Библиотекарь", "Главный")

        println("Тестовые данные загружены успешно!")
    }

    private fun category(name: String, description: String): Category =
        categoryRepository.findAll().firstOrNull { it.name == name }
            ?: categoryRepository.save(Category(name = name, description = description))

    private fun author(firstName: String, lastName: String, birthDate: LocalDate, biography: String): Author =
        authorRepository.findAll().firstOrNull { it.firstName == firstName && it.lastName == lastName }
            ?: authorRepository.save(
                Author(firstName = firstName, lastName = lastName).apply {
                    this.birthDate = birthDate
                    this.biography = biography
                }
            )

    private fun book(
        title: String, isbn: String, date: LocalDate, copies: Int, author: Author, category: Category
    ): Book =
        bookRepository.findAll().firstOrNull { it.title == title }
            ?: bookRepository.save(
                Book(
                    title = title,
                    isbn = isbn,
                    publicationDate = date,
                    availableCopies = copies,
                    author = author,
                    category = category
                )
            )

    // Пароль хранится только в виде BCrypt-хеша. Старые записи с открытым паролем перезаписываются.
    private fun user(email: String, password: String, firstName: String, lastName: String): User {
        val existing = userRepository.findAll().firstOrNull { it.email == email }
        if (existing == null) {
            return userRepository.save(
                User(email = email, password = passwordEncoder.encode(password), firstName = firstName, lastName = lastName)
            )
        }
        if (!existing.password.startsWith("\$2")) {
            existing.password = passwordEncoder.encode(password)
            return userRepository.save(existing)
        }
        return existing
    }
}