package com.example.library.controller

import com.example.library.dto.LoginRequest
import com.example.library.service.UserService
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.context.HttpSessionSecurityContextRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val userService: UserService
) {

    private val securityContextRepository = HttpSessionSecurityContextRepository()

    @PostMapping("/login")
    fun login(
        @Valid @RequestBody loginRequest: LoginRequest,
        request: HttpServletRequest,
        response: HttpServletResponse
    ): ResponseEntity<Any> {
        return try {
            val authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(loginRequest.email, loginRequest.password)
            )

            val context = SecurityContextHolder.createEmptyContext()
            context.authentication = authentication
            SecurityContextHolder.setContext(context)
            securityContextRepository.saveContext(context, request, response)

            val user = userService.findByEmail(loginRequest.email!!)
                ?: return ResponseEntity.badRequest().body("Пользователь не найден")

            ResponseEntity.ok(
                mapOf(
                    "message" to "Успешный вход в систему",
                    "userId" to user.id,
                    "email" to user.email,
                    "role" to "USER"
                )
            )
        } catch (e: AuthenticationException) {
            ResponseEntity.badRequest().body("Неверный email или пароль")
        }
    }

    @PostMapping("/logout")
    fun logout(request: HttpServletRequest): ResponseEntity<Any> {
        SecurityContextHolder.clearContext()
        request.getSession(false)?.invalidate()
        return ResponseEntity.ok("Успешный выход из системы")
    }
}