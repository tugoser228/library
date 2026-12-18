package com.example.library.controller

import com.example.library.dto.CategoryDTO
import com.example.library.entity.Category
import com.example.library.service.CategoryService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/categories")
class CategoryController(private val categoryService: CategoryService) {

    @GetMapping
    fun getAllCategories(): ResponseEntity<List<CategoryDTO>> =
        ResponseEntity.ok(categoryService.findAll().map { it.toDto() })

    @GetMapping("/{id}")
    fun getCategoryById(@PathVariable id: Long): ResponseEntity<CategoryDTO> {
        val category = categoryService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(category.toDto())
    }

    @PostMapping
    fun createCategory(@Valid @RequestBody dto: CategoryDTO): ResponseEntity<CategoryDTO> {
        if (categoryService.existsByName(dto.name!!)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build()
        }
        val category = Category(name = dto.name, description = dto.description)
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.save(category).toDto())
    }

    @PutMapping("/{id}")
    fun updateCategory(@PathVariable id: Long, @Valid @RequestBody dto: CategoryDTO): ResponseEntity<CategoryDTO> {
        val existing = categoryService.findById(id) ?: return ResponseEntity.notFound().build()
        existing.name = dto.name!!
        existing.description = dto.description
        return ResponseEntity.ok(categoryService.save(existing).toDto())
    }

    @DeleteMapping("/{id}")
    fun deleteCategory(@PathVariable id: Long): ResponseEntity<Void> {
        categoryService.findById(id) ?: return ResponseEntity.notFound().build()
        categoryService.deleteById(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/search")
    fun searchCategories(@RequestParam name: String): ResponseEntity<List<CategoryDTO>> =
        ResponseEntity.ok(categoryService.searchByName(name).map { it.toDto() })

    private fun Category.toDto() = CategoryDTO(id = id, name = name, description = description)
}