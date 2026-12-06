package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.PreparationToolCrossRef

@Dao
interface PreparationToolCrossRefDao {

    @Upsert
    suspend fun upsertAll(relations: List<PreparationToolCrossRef>)

    @Query("""
        DELETE FROM preparation_tool_links
        WHERE preparationId = :preparationId
    """)
    suspend fun deleteByPreparationId(preparationId: Int)
}
