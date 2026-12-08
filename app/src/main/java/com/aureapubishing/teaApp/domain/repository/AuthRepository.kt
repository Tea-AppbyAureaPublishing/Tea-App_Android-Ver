package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.data.remote.dto.AuthResponseDto

interface AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): AuthResponseDto

    suspend fun register(
        name: String,
        email: String,
        password: String
    ): AuthResponseDto

    suspend fun logout()
}
