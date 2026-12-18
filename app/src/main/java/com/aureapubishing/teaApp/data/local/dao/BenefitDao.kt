package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Upsert
import androidx.room.Query
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BenefitDao {

    @Query("SELECT COUNT(*) FROM benefits")
    suspend fun countBenefits(): Int
    @Query("SELECT * FROM benefits")
    fun getAllBenefits(): Flow<List<BenefitEntity>>

    @Upsert
    suspend fun insertAll(benefits: List<BenefitEntity>)

    @Query("DELETE FROM benefits")
    suspend fun deleteAll()
}
