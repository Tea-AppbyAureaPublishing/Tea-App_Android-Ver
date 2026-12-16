package com.aureapubishing.teaApp.data.local.dao.infusion

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionStoreListingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InfusionStoreListingDao {

    @Query("""
        SELECT * FROM infusion_store_listings
        WHERE infusionId = :infusionId
        ORDER BY name ASC
    """)
    fun getListingsByInfusionId(
        infusionId: Int
    ): Flow<List<InfusionStoreListingEntity>>

    @Upsert
    suspend fun upsertAll(
        listings: List<InfusionStoreListingEntity>
    )

    @Query("""
        DELETE FROM infusion_store_listings
        WHERE infusionId = :infusionId
    """)
    suspend fun deleteByInfusionId(infusionId: Int)
}
