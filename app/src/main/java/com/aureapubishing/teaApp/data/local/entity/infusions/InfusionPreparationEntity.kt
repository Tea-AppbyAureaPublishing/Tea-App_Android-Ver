package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "infusion_preparations",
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
data class InfusionPreparationEntity(
    @PrimaryKey
    val id: Int,
    val infusionId: Int,
    val name: String,
    val method: String?,
    val temperature: String,
    val time: String,
    val quantity: String,
    val instructions: String?,
    val isPrimary: Boolean
)