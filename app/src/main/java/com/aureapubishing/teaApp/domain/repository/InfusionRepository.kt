package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Infusion
import kotlinx.coroutines.flow.Flow

interface InfusionRepository {

    fun observeInfusion(): Flow<List<Infusion>>

    suspend fun getInfusionById(id: Int): Infusion?

    suspend fun refreshCatalog(
        page: Int = 1,
        limit: Int = 20
    )

    suspend fun refreshInfusionDetail(id: Int)

    suspend fun searchInfusion(
        search: String? = null,
        benefits: List<String> = emptyList(),
        notes: List<String> = emptyList(),
        types: List<String> = emptyList(),
        sort: String = "asc"
    ): List<Infusion>
}
