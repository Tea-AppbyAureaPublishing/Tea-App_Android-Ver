package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionPreparationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InfusionPreparationDao {

    @Query("""
        SELECT * FROM infusion_preparations
        WHERE infusionId = :infusionId
        ORDER BY isPrimary DESC, name ASC
    """)
    fun getPreparationsByInfusionId(
        infusionId: Int
    ): Flow<List<InfusionPreparationEntity>>

    @Query("""
        SELECT * FROM infusion_preparations
        WHERE id = :id
    """)
    suspend fun getPreparationById(
        id: Int
    ): InfusionPreparationEntity?

    @Upsert
    suspend fun upsertAll(
        preparations: List<InfusionPreparationEntity>
    )

    @Query("""
        DELETE FROM infusion_preparations
        WHERE infusionId = :infusionId
    """)
    suspend fun deleteByInfusionId(
        infusionId: Int
    )
}
