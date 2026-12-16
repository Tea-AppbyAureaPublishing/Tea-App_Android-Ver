package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "infusion_store_listings",
    foreignKeys = [
        ForeignKey(
            entity = InfusionEntity::class,
            parentColumns = ["id"],
            childColumns = ["infusionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["infusionId"])
    ]
)
data class InfusionStoreListingEntity(
    @PrimaryKey
    val id: Int,
    val infusionId: Int,
    val name: String,
    val websiteUrl: String,
    val productUrl: String,
    val price: String?,
    val currency: String?,
    val checkedAt: String?
)
