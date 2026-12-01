package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.local.dao.BenefitDao
import com.aureapubishing.teaApp.data.local.dao.TastingNoteDao
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.repository.CatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CatalogRepositoryImpl @Inject constructor(
    private val benefitDao: BenefitDao,
    private val tastingNoteDao: TastingNoteDao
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

    private fun BenefitEntity.toDomain() = Benefit(
        code = code,
        label = label
    )

    private fun TastingNoteEntity.toDomain() = TastingNote(
        code = code,
        label = label
    )
}
