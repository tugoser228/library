package com.example.library.controller

import com.example.library.dto.UserDTO
import com.example.library.entity.User
import com.example.library.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {

    @GetMapping
    fun getAllUsers(): ResponseEntity<List<UserDTO>> =
        ResponseEntity.ok(userService.findAll().map { it.toDto() })

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: Long): ResponseEntity<UserDTO> {
        val user = userService.findById(id) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(user.toDto())
    }

    @GetMapping("/email/{email}")
    fun getUserByEmail(@PathVariable email: String): ResponseEntity<UserDTO> {
        val user = userService.findByEmail(email) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(user.toDto())
    }

    private fun User.toDto() = UserDTO(
        id = id,
        email = email,
        firstName = firstName,
        lastName = lastName,
        createdAt = createdAt
    )
}