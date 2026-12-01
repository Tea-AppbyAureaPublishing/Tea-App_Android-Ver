package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TastingNoteDao {

    @Query("SELECT COUNT(*) FROM tasting_notes")
    suspend fun countTastingNotes(): Int
    @Query("SELECT * FROM tasting_notes ORDER BY rowid ASC")
    fun getAllTastingNotes(): Flow<List<TastingNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(notes: List<TastingNoteEntity>)

    @Query("DELETE FROM tasting_notes")
    suspend fun deleteAll()
}
