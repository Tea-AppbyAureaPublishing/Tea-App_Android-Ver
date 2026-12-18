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
