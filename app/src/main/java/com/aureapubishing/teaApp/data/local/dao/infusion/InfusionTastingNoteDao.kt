package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsTastingNoteCrossRef

@Dao
interface InfusionTastingNoteDao {

    @Upsert
    suspend fun upsertAll(relations: List<InfusionsTastingNoteCrossRef>)

    @Query("DELETE FROM infusion_tasting_notes WHERE infusionId = :infusionId")
    suspend fun deleteByInfusionId(infusionId: Int)
}
