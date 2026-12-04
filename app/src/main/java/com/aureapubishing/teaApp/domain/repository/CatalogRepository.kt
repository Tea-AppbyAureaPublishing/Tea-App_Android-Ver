
package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {

    fun getBenefits(): Flow<List<Benefit>>

    fun getTastingNotes(): Flow<List<TastingNote>>

    suspend fun syncCatalog()
}
