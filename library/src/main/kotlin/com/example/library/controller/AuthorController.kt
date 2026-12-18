package com.example.library.controller

import com.example.library.dto.AuthorDTO
import com.example.library.entity.Author
import com.example.library.service.AuthorService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/authors")
class AuthorController(private val authorService: AuthorService) {

    @GetMapping
    fun getAllAuthors(): ResponseEntity<List<AuthorDTO>> =
        ResponseEntity.ok(authorService.findAll().map { it.toDto() })

    @GetMapping("/{id}")
    fun getAuthorById(@PathVariable id: Long): ResponseEntity<AuthorDTO> {
        val author = authorService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(author.toDto())
    }

    @PostMapping
    fun createAuthor(@Valid @RequestBody dto: AuthorDTO): ResponseEntity<AuthorDTO> {
        val author = Author(firstName = dto.firstName!!, lastName = dto.lastName!!).apply {
            birthDate = dto.birthDate
            biography = dto.biography
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(authorService.save(author).toDto())
    }

    @PutMapping("/{id}")
    fun updateAuthor(@PathVariable id: Long, @Valid @RequestBody dto: AuthorDTO): ResponseEntity<AuthorDTO> {
        val existing = authorService.findById(id) ?: return ResponseEntity.notFound().build()
        existing.firstName = dto.firstName!!
        existing.lastName = dto.lastName!!
        existing.birthDate = dto.birthDate
        existing.biography = dto.biography
        return ResponseEntity.ok(authorService.save(existing).toDto())
    }

    @DeleteMapping("/{id}")
    fun deleteAuthor(@PathVariable id: Long): ResponseEntity<Void> {
        authorService.findById(id) ?: return ResponseEntity.notFound().build()
        authorService.deleteById(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/search")
    fun searchAuthors(@RequestParam name: String): ResponseEntity<List<AuthorDTO>> =
        ResponseEntity.ok(authorService.searchByName(name).map { it.toDto() })

    private fun Author.toDto() = AuthorDTO(
        id = id,
        firstName = firstName,
        lastName = lastName,
        birthDate = birthDate,
        biography = biography
    )
}