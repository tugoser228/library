package com.example.library

import com.example.library.entity.Author
import com.example.library.entity.Book
import com.example.library.entity.Category
import com.example.library.repository.AuthorRepository
import com.example.library.repository.BookRepository
import com.example.library.repository.CategoryRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class LibraryApplication {

	@Bean
	fun demoData(
		bookRepository: BookRepository,
		authorRepository: AuthorRepository,
		categoryRepository: CategoryRepository
	) = CommandLineRunner {

		if (authorRepository.count() == 0L) {
			val pushkin = authorRepository.save(Author(firstName = "Александр", lastName = "Пушкин"))
			val gogol = authorRepository.save(Author(firstName = "Николай", lastName = "Гоголь"))
			val classic = categoryRepository.save(Category(name = "Классика"))
			bookRepository.save(Book(
				title = "Евгений Онегин",
				isbn = "777-111",
				author = pushkin,
				category = classic,
				availableCopies = 10
			))

			bookRepository.save(Book(
				title = "Мертвые души",
				isbn = "777-222",
				author = gogol,
				category = classic,
				availableCopies = 5
			))

			println("=== ДАННЫЕ ДЛЯ ЛАБЫ 4 ЗАГРУЖЕНЫ ===")
		}
	}
}

fun main(args: Array<String>) {
	runApplication<LibraryApplication>(*args)
}