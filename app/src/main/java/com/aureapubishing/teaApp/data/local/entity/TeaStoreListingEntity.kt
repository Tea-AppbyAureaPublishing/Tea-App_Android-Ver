package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "tea_store_listings",
    foreignKeys = [
        ForeignKey(
            entity = TeaEntity::class,
            parentColumns = ["id"],
            childColumns = ["teaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["teaId"])
    ]
)
data class TeaStoreListingEntity(
    @PrimaryKey
    val id: Int,
    val teaId: Int,
    val name: String,
    val websiteUrl: String,
    val productUrl: String,
    val price: String?,
    val currency: String?,
    val checkedAt: String?
)
