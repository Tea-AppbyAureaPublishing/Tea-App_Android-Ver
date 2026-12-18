package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.PreparationEntity
import com.aureapubishing.teaApp.data.local.relation.PreparationWithTools
import kotlinx.coroutines.flow.Flow

@Dao
interface PreparationDao {

    // Preparaciones de un té
    @Transaction
    @Query("""
        SELECT * FROM preparations
        WHERE teaId = :teaId
        ORDER BY isPrimary DESC, name ASC
    """)
    fun getPreparationsByTeaId(
        teaId: Int
    ): Flow<List<PreparationWithTools>>

    // Obtener una preparación concreta
    @Transaction
    @Query("""
        SELECT * FROM preparations
        WHERE id = :id
    """)
    suspend fun getPreparationById(
        id: Int
    ): PreparationWithTools?

    // Insertar o actualizar preparaciones
    @Upsert
    suspend fun upsertAll(
        preparations: List<PreparationEntity>
    )

    // Eliminar las preparaciones de un té
    @Query("""
        DELETE FROM preparations
        WHERE teaId = :teaId
    """)
    suspend fun deleteByTeaId(
        teaId: Int
    )
}
