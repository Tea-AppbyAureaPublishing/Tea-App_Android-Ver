
package com.aureapubishing.teaApp.data.repository

import androidx.room.withTransaction
import com.aureapubishing.teaApp.data.local.database.AppDatabase
import com.aureapubishing.teaApp.data.local.dao.BenefitDao
import com.aureapubishing.teaApp.data.local.dao.TastingNoteDao
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.repository.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogRepositoryImpl @Inject constructor(
    // La base de datos hay que envolverla en un LocalDataSource
    // DAOs -> LocalDataSource -> Repository
    private val benefitDao: BenefitDao,
    private val tastingNoteDao: TastingNoteDao,
    private val database: AppDatabase,
    private val catalogApi: CatalogApiService
) : CatalogRepository {

    override fun getBenefits(): Flow<List<Benefit>> {
        return benefitDao.getAllBenefits().map { benefits ->
            benefits.map { it.toDomain() }
        }
    }

    override fun getTastingNotes(): Flow<List<TastingNote>> {
        return tastingNoteDao.getAllTastingNotes().map { notes ->
            notes.map { it.toDomain() }
        }
    }

    override suspend fun syncCatalog() {

        // Cargar los beneficios del backend.
        val remoteBenefits = catalogApi.getBenefits().data

        // Cargar las notas de cata.
        val remoteTastingNotes = catalogApi.getTastingNotes().data

        require(remoteBenefits.isNotEmpty()) {
            "El backend ha devuelto una lista de beneficios vacía."
        }

        require(remoteTastingNotes.isNotEmpty()) {
            "El backend ha devuelto una lista de notas de cata vacía."
        }

        // De respuestas remotas a entidades Room.
        val benefitEntities = remoteBenefits.map { dto ->
            BenefitEntity(
                code = dto.code,
                serverId = dto.id,
                label = dto.label
            )
        }

        val tastingNoteEntities = remoteTastingNotes.map { dto ->
            TastingNoteEntity(
                code = dto.code,
                serverId = dto.id,
                label = dto.label
            )
        }

        // Se actualizan ambas tablas a la vez
        database.withTransaction {

            benefitDao.deleteAll()
            tastingNoteDao.deleteAll()

            benefitDao.insertAll(benefitEntities)
            tastingNoteDao.insertAll(tastingNoteEntities)
        }
    }

    private fun BenefitEntity.toDomain() = Benefit(
        code = code,
        label = label
    )

    private fun TastingNoteEntity.toDomain() = TastingNote(
        code = code,
        label = label
    )
}
