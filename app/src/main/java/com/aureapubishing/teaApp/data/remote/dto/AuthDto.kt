package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequestDto(
    val name: String,
    val email: String,
    val password: String
)

@Serializable
data class AuthUserDto(
    val id: Int,
    val name: String,
    val email: String,
    val createdAt: String
)

@Serializable
data class AuthResponseDto(
    val user: AuthUserDto,
    val token: String
)

@Serializable
data class AuthErrorDto(
    val message: String
)

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val email: String
)
@Serializable
data class UpdateProfileRequestDto(
    val name: String? = null,
    val email: String? = null
)

@Serializable
data class ChangePasswordRequestDto(
    val currentPassword: String,
    val newPassword: String
)