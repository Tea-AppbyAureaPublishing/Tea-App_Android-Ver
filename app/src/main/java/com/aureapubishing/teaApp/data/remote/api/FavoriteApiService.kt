package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.AddFavoriteRequestDto
import com.aureapubishing.teaApp.data.remote.dto.AddFavoriteResponseDto
import com.aureapubishing.teaApp.data.remote.dto.FavoritesResponseDto
import com.aureapubishing.teaApp.data.remote.dto.RemoveFavoriteResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

// Todas las rutas requieren JWT (lo añade AuthInterceptor).
interface FavoritesApiService {

    @GET("api/favorites")
    suspend fun getFavorites(): FavoritesResponseDto

    @POST("api/favorites")
    suspend fun addFavorite(
        @Body request: AddFavoriteRequestDto
    ): AddFavoriteResponseDto

    // type: "tea" | "infusion"
    @DELETE("api/favorites/{type}/{id}")
    suspend fun removeFavorite(
        @Path("type") type: String,
        @Path("id") id: Int
    ): RemoveFavoriteResponseDto
}