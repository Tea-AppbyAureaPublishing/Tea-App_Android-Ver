package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.BenefitDto
import com.aureapubishing.teaApp.data.remote.dto.TastingNoteDto
import kotlinx.serialization.Serializable
import retrofit2.http.GET

@Serializable
data class CatalogResponse<T>(
    val data: List<T>
)

interface CatalogApiService {

    @GET("api/benefits")
    suspend fun getBenefits(): CatalogResponse<BenefitDto>

    @GET("api/tasting-notes")
    suspend fun getTastingNotes(): CatalogResponse<TastingNoteDto>
}
