package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.remote.dto.AuthResponseDto

// Los Repository no pertenecen a la capa de dominio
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
