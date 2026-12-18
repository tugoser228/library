package com.example.library.service

import com.example.library.entity.Category

interface CategoryService {
    fun findAll(): List<Category>
    fun findById(id: Long): Category?
    fun save(category: Category): Category
    fun deleteById(id: Long)
    fun findByName(name: String): Category?
    fun searchByName(name: String): List<Category>
    fun existsByName(name: String): Boolean
}