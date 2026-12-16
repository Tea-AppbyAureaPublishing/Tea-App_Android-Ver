
package com.aureapubishing.teaApp.data.remote.api

import com.aureapubishing.teaApp.data.remote.dto.BenefitDto
import com.aureapubishing.teaApp.data.remote.dto.InfusionApi
import com.aureapubishing.teaApp.data.remote.dto.InfusionDetailApi
import com.aureapubishing.teaApp.data.remote.dto.TastingNoteDto
import com.aureapubishing.teaApp.data.remote.dto.TeaDetailDto
import com.aureapubishing.teaApp.data.remote.dto.TeaListResponseDto
import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

@Serializable
data class CatalogResponse<T>(
    val data: List<T>
)

interface CatalogApiService {

    // Beneficios
    @GET("api/benefits")
    suspend fun getBenefits(): CatalogResponse<BenefitDto>

    // Notas de Cata
    @GET("api/tasting-notes")
    suspend fun getTastingNotes(): CatalogResponse<TastingNoteDto>

    // Paginación de tés
    @GET("api/teas")
    suspend fun getTeas(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("search") search: String? = null,
        @Query("benefits") benefits: String? = null,
        @Query("notes") notes: String? = null,
        @Query("types") types: String? = null,
        @Query("sort") sort: String = "asc"
    ): TeaListResponseDto

    //Listado de tés
    @GET("api/teas/{id}")
    suspend fun getTeaById(
        @Path("id") id: Int
    ): TeaDetailDto

    @GET("api/infusions")
    suspend fun getInfusions(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20,
        @Query("search") search: String? = null,
        @Query("benefits") benefits: String? = null,
        @Query("notes") notes: String? = null,
        @Query("sort") sort: String = "asc"
    ): CatalogResponse<InfusionApi>

    @GET("api/infusions/{id}")
    suspend fun getInfusionById(@Path("id") id: Int): InfusionDetailApi
}
