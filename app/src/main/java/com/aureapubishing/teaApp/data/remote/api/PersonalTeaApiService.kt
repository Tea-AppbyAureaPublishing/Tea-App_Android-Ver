
package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateResponseDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface PersonalTeaApiService {

    @GET("api/personal-teas")
    //suspend fun getPersonalTeas(): PersonalTeaListResponseDto

    // Lo ideal seria usar response
    suspend fun getPersonalTeas(): Response<PersonalTeaListResponseDto>

    @POST("api/personal-teas")
    suspend fun createPersonalTea(
        @Body request: PersonalTeaCreateRequestDto
    ): PersonalTeaCreateResponseDto
}

@kotlinx.serialization.Serializable
data class PersonalTeaListResponseDto(
    val data: List<PersonalTeaDto>
)
