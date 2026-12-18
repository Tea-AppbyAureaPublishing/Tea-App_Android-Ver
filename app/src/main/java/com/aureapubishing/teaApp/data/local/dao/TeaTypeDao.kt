package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.TeaTypeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TeaTypeDao {

    @Query("SELECT * FROM tea_types ORDER BY name ASC")
    fun getAllTeaTypes(): Flow<List<TeaTypeEntity>>

    @Query("SELECT * FROM tea_types WHERE id = :id")
    suspend fun getTeaTypeById(id: Int): TeaTypeEntity?

    @Upsert
    suspend fun insertAll(types: List<TeaTypeEntity>)

    @Query("DELETE FROM tea_types")
    suspend fun deleteAll()
}
