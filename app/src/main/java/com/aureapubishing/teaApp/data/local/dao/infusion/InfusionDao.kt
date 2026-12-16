package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionEntity
import com.aureapubishing.teaApp.data.local.relation.InfusionWithRelations
import kotlinx.coroutines.flow.Flow

@Dao
interface InfusionDao {

    // Las infusiones con sus relaciones
    @Transaction
    @Query("SELECT * FROM infusions ORDER BY name ASC")
    fun getAllInfusions(): Flow<List<InfusionWithRelations>>

    // Infusión concreta con sus relaciones
    @Transaction
    @Query("SELECT * FROM infusions WHERE id = :id")
    suspend fun getInfusionById(id: Int): InfusionWithRelations?

    // Insertar o actualizar infusiones sin borrar sus relaciones
    @Upsert
    suspend fun upsertAll(infusions: List<InfusionEntity>)

    // Eliminar todas las infusiones
    @Query("DELETE FROM infusions")
    suspend fun deleteAll()
}