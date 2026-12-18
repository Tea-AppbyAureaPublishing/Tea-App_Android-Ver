package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.PreparationToolEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PreparationToolDao {

    @Query("SELECT * FROM preparation_tools ORDER BY name ASC")
    fun getAllTools(): Flow<List<PreparationToolEntity>>

    @Query("SELECT * FROM preparation_tools WHERE id = :id")
    suspend fun getToolById(id: Int): PreparationToolEntity?

    @Upsert
    suspend fun upsertAll(tools: List<PreparationToolEntity>)

    @Query("DELETE FROM preparation_tools")
    suspend fun deleteAll()
}
