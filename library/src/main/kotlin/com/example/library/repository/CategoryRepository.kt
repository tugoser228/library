
package com.example.library.repository

import com.example.library.entity.Category
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CategoryRepository : JpaRepository<Category, Long> {

    fun findByName(name: String): Category?

    fun findByNameContainingIgnoreCase(name: String): List<Category>

    fun existsByName(name: String): Boolean
}
