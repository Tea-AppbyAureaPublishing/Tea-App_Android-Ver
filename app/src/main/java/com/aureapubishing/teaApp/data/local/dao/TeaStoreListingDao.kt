package com.aureapubishing.teaApp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.TeaStoreListingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TeaStoreListingDao {

    @Query("""
        SELECT * FROM tea_store_listings
        WHERE teaId = :teaId
        ORDER BY name ASC
    """)
    fun getListingsByTeaId(teaId: Int): Flow<List<TeaStoreListingEntity>>

    @Upsert
    suspend fun upsertAll(listings: List<TeaStoreListingEntity>)

    @Query("DELETE FROM tea_store_listings WHERE teaId = :teaId")
    suspend fun deleteByTeaId(teaId: Int)
}
