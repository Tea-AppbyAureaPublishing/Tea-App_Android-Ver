package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.TeaTastingNoteCrossRef

@Dao
interface TeaTastingNoteDao {

    @Upsert
    suspend fun upsertAll(relations: List<TeaTastingNoteCrossRef>)

    @Query("DELETE FROM tea_tasting_notes WHERE teaId = :teaId")
    suspend fun deleteByTeaId(teaId: Int)
}
