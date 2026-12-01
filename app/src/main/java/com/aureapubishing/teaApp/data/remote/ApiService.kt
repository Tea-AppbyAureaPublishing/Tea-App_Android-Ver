
package com.aureapubishing.teaApp.data.remote

import com.aureapubishing.teaApp.data.remote.apiConection.InfusionsResponse
import com.aureapubishing.teaApp.data.remote.apiConection.InfusionDetailResponse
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
