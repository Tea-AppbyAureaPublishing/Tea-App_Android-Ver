package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.local.dao.infusion.InfusionDao
import com.aureapubishing.teaApp.data.mapper.toDomain
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InfusionRepositoryImpl @Inject constructor(
    private val infusionDao: InfusionDao
) : InfusionRepository {

    // Observar todas las infusiones guardadas en Room
    override fun observeInfusion(): Flow<List<Infusion>> {
        return infusionDao.getAllInfusions().map { infusions ->
            infusions.map { infusion ->
                infusion.toDomain()
            }
        }
    }

    // Recuperar una infusión concreta
    override suspend fun getInfusionById(id: Int): Infusion? {
        return infusionDao.getInfusionById(id)?.toDomain()
    }

    override suspend fun refreshCatalog(page: Int, limit: Int) {
        // Pendiente de implementar
    }

    override suspend fun refreshInfusionDetail(id: Int) {
        // Pendiente de implementar
    }

    override suspend fun searchInfusion(
        search: String?,
        benefits: List<String>,
        notes: List<String>,
        types: List<String>,
        sort: String
    ): List<Infusion> {
        // Pendiente de implementar
        return emptyList()
    }
}
