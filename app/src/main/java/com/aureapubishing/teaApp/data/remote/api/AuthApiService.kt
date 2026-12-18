package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.AuthResponseDto
import com.aureapubishing.teaApp.data.remote.dto.LoginRequestDto
import com.aureapubishing.teaApp.data.remote.dto.RegisterRequestDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): AuthResponseDto

    @POST("api/auth/register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): AuthResponseDto
}
