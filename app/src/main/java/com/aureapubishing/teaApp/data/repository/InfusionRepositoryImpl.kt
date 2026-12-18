package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.remote.api.InfusionApiService
import com.aureapubishing.teaApp.data.remote.dto.InfusionApi
import com.aureapubishing.teaApp.data.remote.dto.TagApi
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InfusionRepositoryImpl @Inject constructor(
    private val infusionApi: InfusionApiService
) : InfusionRepository {

    // Todo compl
    override val infusions: Flow<List<Infusion>> = MutableStateFlow(listOf<Infusion>())

    override suspend fun getInfusions(): List<Infusion> {
        val remote = mutableListOf<InfusionApi>()

        var page = 1
        var totalPages = 1

        // Se piden todas las páginas del backend.
        do {
            val response = infusionApi.getInfusions(page = page, limit = PAGE_SIZE)
            if (response.data.isEmpty()) break

            remote += response.data
            totalPages = response.pagination?.totalPages ?: 1
            page++
        } while (page <= totalPages)

        return remote
            .distinctBy { it.id }
            .map { it.toDomain() }
    }

    private fun InfusionApi.toDomain() = Infusion(
        id = id,
        name = name,
        description = description,
        botanicalName = botanicalName,
        plantParts = plantParts,
        safetyNotes = safetyNotes,
        benefits = benefits.map { it.toBenefit() },
        tastingNotes = tastingNotes.map { it.toTastingNote() }
    )

    private fun TagApi.toBenefit() = Benefit(code = code, label = label)

    private fun TagApi.toTastingNote() = TastingNote(code = code, label = label)

    private companion object {
        // El backend rechaza limit > 50 con un 400.
        const val PAGE_SIZE = 50
    }
}
