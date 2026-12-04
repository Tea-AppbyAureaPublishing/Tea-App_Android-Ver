package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.InfusionDetailResponse
import com.aureapubishing.teaApp.data.remote.dto.InfusionsResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("api/infusions")
    suspend fun getInfusions(): InfusionsResponse

    @GET("api/infusions/{id}")
    suspend fun getInfusionById(
        @Path("id") id: Int
    ): InfusionDetailResponse
}
