package com.operarios360.domain.model

/**
 * Modelo de dominio para representar un usuario
 */
data class User(
    val id: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String? = null,
    val profileImageUrl: String? = null,
    val isEmailVerified: Boolean = false,
    val userType: UserType = UserType.JOB_SEEKER,
    val createdAt: Long,
    val updatedAt: Long
)

enum class UserType {
    JOB_SEEKER,
    EMPLOYER
}

/**
 * Datos de login
 */
data class LoginRequest(
    val email: String,
    val password: String
)

/**
 * Datos de registro
 */
data class RegisterRequest(
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String? = null,
    val userType: UserType = UserType.JOB_SEEKER
)

/**
 * Respuesta de autenticación
 */
data class AuthResponse(
    val user: User,
    val token: String,
    val refreshToken: String
)
