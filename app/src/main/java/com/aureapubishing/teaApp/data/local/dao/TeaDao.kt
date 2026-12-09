package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.TeaEntity
import com.aureapubishing.teaApp.data.local.relation.TeaWithRelations
import kotlinx.coroutines.flow.Flow

@Dao
interface TeaDao {

    // Los tés con sus relaciones
    @Transaction
    @Query("SELECT * FROM teas ORDER BY name ASC")
    fun getAllTeas(): Flow<List<TeaWithRelations>>

    // Té concreto con sus relaciones
    @Transaction
    @Query("SELECT * FROM teas WHERE id = :id")
    suspend fun getTeaById(id: Int): TeaWithRelations?

    // Insertar o actualizar tés sin borrar sus relaciones
    @Upsert
    suspend fun upsertAll(teas: List<TeaEntity>)

    // Eliminar todos los tés
    @Query("DELETE FROM teas")
    suspend fun deleteAll()
}
