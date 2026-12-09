package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.InfusionApi
import com.aureapubishing.teaApp.data.remote.dto.InfusionsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface InfusionApiService {

    // page >= 1, limit entre 1 y 50 (el backend responde 400 si limit > 50).
    // benefits / notes: códigos separados por comas (OR dentro del grupo, AND entre grupos).
    @GET("api/infusions")
    suspend fun getInfusions(
        @Query("page") page: Int,
        @Query("limit") limit: Int,
        @Query("benefits") benefits: String? = null,
        @Query("notes") notes: String? = null
    ): InfusionsResponse

    // 200 con la ficha directamente (sin "data"), 404 si no existe, 400 si el id no es válido.
    @GET("api/infusions/{id}")
    suspend fun getInfusionById(
        @Path("id") id: Int
    ): InfusionApi
}
