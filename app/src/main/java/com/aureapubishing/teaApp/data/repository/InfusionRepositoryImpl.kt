
package com.aureapubishing.teaApp.data.repository

import androidx.room.withTransaction
import com.aureapubishing.teaApp.data.local.database.AppDatabase
import com.aureapubishing.teaApp.data.local.dao.BenefitDao
import com.aureapubishing.teaApp.data.local.dao.TastingNoteDao
import com.aureapubishing.teaApp.data.local.dao.infusion.InfusionDao
import com.aureapubishing.teaApp.data.local.dao.infusion.InfusionBenefitDao
import com.aureapubishing.teaApp.data.local.dao.infusion.InfusionTastingNoteDao
import com.aureapubishing.teaApp.data.local.dao.infusion.InfusionPreparationDao
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionPreparationEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsBenefitCrossRef
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsTastingNoteCrossRef
import com.aureapubishing.teaApp.data.remote.api.InfusionApiService
import com.aureapubishing.teaApp.data.remote.dto.InfusionApi
import com.aureapubishing.teaApp.data.mapper.toDomain
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.repository.InfusionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InfusionRepositoryImpl @Inject constructor(
    private val api: InfusionApiService,
    private val database: AppDatabase,
    private val infusionDao: InfusionDao,
    private val benefitDao: BenefitDao,
    private val tastingNoteDao: TastingNoteDao,
    private val infusionBenefitDao: InfusionBenefitDao,
    private val infusionTastingNoteDao: InfusionTastingNoteDao,
    private val infusionPreparationDao: InfusionPreparationDao
) : InfusionRepository {

    // Observar las infusiones guardadas en Room
    override fun observeInfusion(): Flow<List<Infusion>> {
        return infusionDao.getAllInfusions().map { infusions ->
            infusions.map { it.toDomain() }
        }
    }

    // Recuperar una infusión con sus relaciones
    override suspend fun getInfusionById(id: Int): Infusion? {
        return infusionDao.getInfusionById(id)?.toDomain()
    }

    // Descargar y guardar una página del catálogo
    override suspend fun refreshCatalog(page: Int, limit: Int) {

        val response = api.getInfusions(
            page = page,
            limit = limit.coerceIn(1, 50)
        )

        saveInfusions(response.data)
    }

    // Descargar y guardar el detalle de una infusión
    override suspend fun refreshInfusionDetail(id: Int) {

        val detail = api.getInfusionById(id)

        saveInfusions(listOf(detail))
    }

    // Guardar las infusiones y sus relaciones en Room
    private suspend fun saveInfusions(infusions: List<InfusionApi>) {

        if (infusions.isEmpty()) return

        database.withTransaction {

            // Guardar beneficios compartidos con los tés
            benefitDao.insertAll(
                infusions
                    .flatMap { it.benefits }
                    .distinctBy { it.code }
                    .map {
                        BenefitEntity(
                            code = it.code,
                            serverId = null,
                            label = it.label
                        )
                    }
            )

            // Guardar notas de cata compartidas con los tés
            tastingNoteDao.insertAll(
                infusions
                    .flatMap { it.tastingNotes }
                    .distinctBy { it.code }
                    .map {
                        TastingNoteEntity(
                            code = it.code,
                            serverId = null,
                            label = it.label
                        )
                    }
            )

            // Guardar las infusiones
            infusionDao.upsertAll(
                infusions.map { infusion ->
                    InfusionEntity(
                        id = infusion.id,
                        name = infusion.name,
                        description = infusion.description,
                        botanicalName = infusion.botanicalName,
                        safetyNotes = infusion.safetyNotes
                    )
                }
            )

            // Guardar relaciones y preparaciones
            infusions.forEach { infusion ->

                // Sustituir beneficios anteriores
                infusionBenefitDao.deleteByInfusionId(infusion.id)

                infusionBenefitDao.upsertAll(
                    infusion.benefits.map { benefit ->
                        InfusionsBenefitCrossRef(
                            infusionId = infusion.id,
                            benefitCode = benefit.code
                        )
                    }
                )

                // Sustituir notas de cata anteriores
                infusionTastingNoteDao.deleteByInfusionId(infusion.id)

                infusionTastingNoteDao.upsertAll(
                    infusion.tastingNotes.map { note ->
                        InfusionsTastingNoteCrossRef(
                            infusionId = infusion.id,
                            tastingNoteCode = note.code
                        )
                    }
                )

                // Sustituir preparaciones anteriores
                infusionPreparationDao.deleteByInfusionId(infusion.id)

                infusionPreparationDao.upsertAll(
                    infusion.preparations.map { preparation ->
                        InfusionPreparationEntity(
                            id = preparation.id,
                            infusionId = infusion.id,
                            name = preparation.name.orEmpty(),
                            method = preparation.method,
                            temperature = preparation.temperature.orEmpty(),
                            time = preparation.time.orEmpty(),
                            quantity = preparation.quantity.orEmpty(),
                            instructions = preparation.instructions,
                            isPrimary = preparation.isPrimary
                        )
                    }
                )
            }
        }
    }

    // Buscar infusiones
    override suspend fun searchInfusion(
        search: String?,
        benefits: List<String>,
        notes: List<String>,
        types: List<String>,
        sort: String
    ): List<Infusion> {

        val response = api.getInfusions(
            page = 1,
            limit = 50,
            benefits = benefits
                .takeIf { it.isNotEmpty() }
                ?.joinToString(","),
            notes = notes
                .takeIf { it.isNotEmpty() }
                ?.joinToString(",")
        )

        var results = response.data.map { it.toDomain() }

        // Filtrar por nombre, descripción o nombre botánico
        if (!search.isNullOrBlank()) {
            results = results.filter { infusion ->
                infusion.name.contains(search, ignoreCase = true) ||
                        infusion.description.contains(search, ignoreCase = true) ||
                        infusion.botanicalName.orEmpty()
                            .contains(search, ignoreCase = true)
            }
        }

        // Ordenar resultados
        results = if (sort.equals("desc", ignoreCase = true)) {
            results.sortedByDescending { it.name }
        } else {
            results.sortedBy { it.name }
        }

        // El endpoint actual no admite filtros por tipo.
        // Tampoco existe un campo de tipo en el modelo Infusion.

        return results
    }
}
