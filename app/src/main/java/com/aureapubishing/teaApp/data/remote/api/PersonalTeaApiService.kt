
package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateResponseDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PersonalTeaApiService {

    @GET("api/personal-teas")
    suspend fun getPersonalTeas(): PersonalTeaListResponseDto

    @POST("api/personal-teas")
    suspend fun createPersonalTea(
        @Body request: PersonalTeaCreateRequestDto
    ): PersonalTeaCreateResponseDto

    @GET("api/personal-teas/{id}")
    suspend fun getPersonalTea(@Path("id") id: Int): PersonalTeaResponseDto
}

@kotlinx.serialization.Serializable
data class PersonalTeaListResponseDto(
    val data: List<PersonalTeaDto>
)
@kotlinx.serialization.Serializable
data class PersonalTeaResponseDto(
    val data: PersonalTeaDto
)