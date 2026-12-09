package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "preparations",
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
data class PreparationEntity(
    @PrimaryKey
    val id: Int,
    val teaId: Int,
    val name: String,
    val method: String?,
    val temperature: String,
    val time: String,
    val quantity: String,
    val instructions: String?,
    val isPrimary: Boolean
)
