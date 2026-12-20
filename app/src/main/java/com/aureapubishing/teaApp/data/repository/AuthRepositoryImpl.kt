package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.local.preferences.AuthTokenDataStore
import com.aureapubishing.teaApp.data.remote.api.AuthApiService
import com.aureapubishing.teaApp.data.remote.dto.AuthResponseDto
import com.aureapubishing.teaApp.data.remote.dto.ChangePasswordRequestDto
import com.aureapubishing.teaApp.data.remote.dto.LoginRequestDto
import com.aureapubishing.teaApp.data.remote.dto.RegisterRequestDto
import com.aureapubishing.teaApp.data.remote.dto.UpdateProfileRequestDto
import com.aureapubishing.teaApp.data.remote.dto.UserDto
import com.aureapubishing.teaApp.domain.repository.AuthRepository
import com.aureapubishing.teaApp.domain.repository.FavoritesRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApiService,
    private val tokenDataStore: AuthTokenDataStore,
    private val favoritesRepository: FavoritesRepository
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): AuthResponseDto {
        val response = authApi.login(
            LoginRequestDto(
                email = email.trim(),
                password = password
            )
        )

        tokenDataStore.saveToken(response.token)

        return response
    }

    override suspend fun register(
        name: String,
        email: String,
        password: String
    ): AuthResponseDto {
        val response = authApi.register(
            RegisterRequestDto(
                name = name.trim(),
                email = email.trim(),
                password = password
            )
        )

        tokenDataStore.saveToken(response.token)

        return response
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()

        // Los favoritos pertenecen a la sesión que se cierra.
        favoritesRepository.clear()
    }

    override suspend fun getCurrentUser(): UserDto =
        authApi.getCurrentUser()

}
