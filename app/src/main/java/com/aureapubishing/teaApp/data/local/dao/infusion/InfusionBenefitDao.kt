package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsBenefitCrossRef

@Dao
interface InfusionBenefitDao {

    @Upsert
    suspend fun upsertAll(relations: List<InfusionsBenefitCrossRef>)

    @Query("DELETE FROM infusions_benefits WHERE infusionId = :infusionId")
    suspend fun deleteByInfusionId(infusionId: Int)
}
