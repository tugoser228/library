package com.example.library.service

import com.example.library.entity.Category
import com.example.library.repository.CategoryRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CategoryServiceImpl(
    private val categoryRepository: CategoryRepository
) : CategoryService {

    override fun findAll(): List<Category> =
        categoryRepository.findAll()

    override fun findById(id: Long): Category? =
        categoryRepository.findById(id).orElse(null)

    override fun save(category: Category): Category =
        categoryRepository.save(category)

    override fun deleteById(id: Long) {
        categoryRepository.deleteById(id)
    }

    override fun findByName(name: String): Category? =
        categoryRepository.findByName(name)

    override fun searchByName(name: String): List<Category> =
        categoryRepository.findByNameContainingIgnoreCase(name)

    override fun existsByName(name: String): Boolean =
        categoryRepository.existsByName(name)
}