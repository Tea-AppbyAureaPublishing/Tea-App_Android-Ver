
package com.aureapubishing.teaApp.data.repository

import android.util.Log
import androidx.room.withTransaction
import com.aureapubishing.teaApp.data.local.database.AppDatabase
import com.aureapubishing.teaApp.data.local.dao.*
import com.aureapubishing.teaApp.data.local.entity.TeaBenefitCrossRef
import com.aureapubishing.teaApp.data.local.entity.TeaTastingNoteCrossRef
import com.aureapubishing.teaApp.data.mapper.*
import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.domain.model.Tea
import com.aureapubishing.teaApp.domain.repository.TeaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TeaRepositoryImpl @Inject constructor(
    private val api: CatalogApiService,
    private val database: AppDatabase,
    private val teaDao: TeaDao,
    private val teaTypeDao: TeaTypeDao,
    private val benefitDao: BenefitDao,
    private val tastingNoteDao: TastingNoteDao,
    private val teaBenefitDao: TeaBenefitDao,
    private val teaTastingNoteDao: TeaTastingNoteDao,
    private val preparationDao: PreparationDao,
    private val preparationToolDao: PreparationToolDao,
    private val preparationToolCrossRefDao: PreparationToolCrossRefDao,
    private val teaStoreListingDao: TeaStoreListingDao
) : TeaRepository {

    // Observar el catálogo local
    override fun observeTeas(): Flow<List<Tea>> {
        return teaDao.getAllTeas().map { teas ->
            teas.map { it.toDomain() }
        }
    }

    // Recuperar un té desde Room
    override suspend fun getTeaById(id: Int): Tea? {
        val localTea = teaDao.getTeaById(id) ?: return null

        val preparations = preparationDao
            .getPreparationsByTeaId(id)
            .first()

        return localTea.toDomain(preparations)
    }

    // Descargar y guardar una página del catálogo
    override suspend fun refreshCatalog(page: Int, limit: Int) {
        Log.d("TEA_NETWORK", "Solicitando catálogo al backend...")
        val response = api.getTeas(
            page = page,
            limit = limit
        )
        Log.d("TEA_NETWORK", "Catálogo recibido: ${response.data.size} tés")

        database.withTransaction {
            val teas = response.data

            // Tipos
            teaTypeDao.insertAll(
                teas.map { it.type.toEntity() }.distinctBy { it.id }
            )

            // Beneficios
            benefitDao.insertAll(
                teas.flatMap { it.benefits }
                    .distinctBy { it.code }
                    .map { it.toEntity() }
            )

            // Notas de cata
            tastingNoteDao.insertAll(
                teas.flatMap { it.tastingNotes }
                    .distinctBy { it.code }
                    .map { it.toEntity() }
            )

            // Tés
            teaDao.upsertAll(
                teas.map { it.toTeaEntity() }
            )

            // Preparaciones incluidas en el catálogo
            preparationDao.upsertAll(
                teas.flatMap { tea ->
                    tea.preparations.map { preparation ->
                        preparation.toEntity(tea.id)
                    }
                }
            )

            // Relaciones
            teas.forEach { tea ->
                teaBenefitDao.deleteByTeaId(tea.id)
                teaBenefitDao.upsertAll(
                    tea.benefits.map { benefit ->
                        TeaBenefitCrossRef(
                            teaId = tea.id,
                            benefitCode = benefit.code
                        )
                    }
                )

                teaTastingNoteDao.deleteByTeaId(tea.id)
                teaTastingNoteDao.upsertAll(
                    tea.tastingNotes.map { note ->
                        TeaTastingNoteCrossRef(
                            teaId = tea.id,
                            tastingNoteCode = note.code
                        )
                    }
                )
            }
        }
    }

    // Descargar y guardar el detalle completo de un té
    override suspend fun refreshTeaDetail(id: Int) {
        val detail = api.getTeaById(id)

        database.withTransaction {

            // Tipo de té
            teaTypeDao.insertAll(
                listOf(detail.type.toEntity())
            )

            // Beneficios y notas
            benefitDao.insertAll(
                detail.benefits.map { it.toEntity() }
            )

            tastingNoteDao.insertAll(
                detail.tastingNotes.map { it.toEntity() }
            )

            // Té
            teaDao.upsertAll(
                listOf(detail.toTeaEntity())
            )

            // Relaciones de tés
            teaBenefitDao.deleteByTeaId(id)
            teaBenefitDao.upsertAll(
                detail.benefits.map { benefit ->
                    TeaBenefitCrossRef(
                        teaId = id,
                        benefitCode = benefit.code
                    )
                }
            )

            teaTastingNoteDao.deleteByTeaId(id)
            teaTastingNoteDao.upsertAll(
                detail.tastingNotes.map { note ->
                    TeaTastingNoteCrossRef(
                        teaId = id,
                        tastingNoteCode = note.code
                    )
                }
            )

            // Sustituir preparaciones anteriores.
            // Las relaciones con herramientas se eliminan en cascada.
            preparationDao.deleteByTeaId(id)

            preparationDao.upsertAll(
                detail.preparations.map { it.toEntity(id) }
            )

            // Herramientas
            val tools = detail.preparations
                .flatMap { it.tools }
                .distinctBy { it.id }

            preparationToolDao.upsertAll(
                tools.map { it.toEntity() }
            )

            // Relación preparación-herramienta
            val toolRelations = detail.preparations
                .flatMap { it.toToolRelations() }

            preparationToolCrossRefDao.upsertAll(toolRelations)

            // Tiendas
            teaStoreListingDao.deleteByTeaId(id)

            teaStoreListingDao.upsertAll(
                detail.stores.map { it.toEntity(id) }
            )
        }
    }

    override suspend fun searchTeas(
        search: String?,
        benefits: List<String>,
        notes: List<String>,
        types: List<String>,
        sort: String
    ): List<Tea> {

        val response = api.getTeas(
            page = 1,
            limit = 50,
            search = search?.takeIf { it.isNotBlank() },
            benefits = benefits.takeIf { it.isNotEmpty() }
                ?.joinToString(","),
            notes = notes.takeIf { it.isNotEmpty() }
                ?.joinToString(","),
            types = types.takeIf { it.isNotEmpty() }
                ?.joinToString(","),
            sort = sort
        )

        return response.data.map { it.toDomain() }
    }
}
