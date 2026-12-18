package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.TeaBenefitCrossRef

@Dao
interface TeaBenefitDao {

    @Upsert
    suspend fun upsertAll(relations: List<TeaBenefitCrossRef>)

    @Query("DELETE FROM tea_benefits WHERE teaId = :teaId")
    suspend fun deleteByTeaId(teaId: Int)
}
