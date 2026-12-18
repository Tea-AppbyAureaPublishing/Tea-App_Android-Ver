package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Tea
import kotlinx.coroutines.flow.Flow

interface TeaRepository {

    fun observeTeas(): Flow<List<Tea>>

    suspend fun getTeaById(id: Int): Tea?

    suspend fun refreshCatalog(
        page: Int = 1,
        limit: Int = 20
    )

    suspend fun refreshTeaDetail(id: Int)

    suspend fun searchTeas(
        search: String? = null,
        benefits: List<String> = emptyList(),
        notes: List<String> = emptyList(),
        types: List<String> = emptyList(),
        sort: String = "asc"
    ): List<Tea>
}
