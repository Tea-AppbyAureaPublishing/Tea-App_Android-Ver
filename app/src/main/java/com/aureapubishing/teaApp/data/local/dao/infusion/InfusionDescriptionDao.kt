package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionDescriptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InfusionDescriptionDao {

    @Query("SELECT * FROM infusions_description ORDER BY id ASC")
    fun getAll(): Flow<List<InfusionDescriptionEntity>>

    @Query("SELECT * FROM infusions_description WHERE id = :id")
    suspend fun getById(id: Int): InfusionDescriptionEntity?

    @Upsert
    suspend fun insertAll(items: List<InfusionDescriptionEntity>)

    @Query("DELETE FROM infusions_description")
    suspend fun deleteAll()
}