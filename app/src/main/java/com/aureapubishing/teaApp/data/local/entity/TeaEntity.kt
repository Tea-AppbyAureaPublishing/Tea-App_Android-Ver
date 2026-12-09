package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "teas",
    foreignKeys = [
        ForeignKey(
            entity = TeaTypeEntity::class,
            parentColumns = ["id"],
            childColumns = ["teaTypeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["teaTypeId"]),
        Index(value = ["name"], unique = true)
    ]
)
data class TeaEntity(
    @PrimaryKey
    val id: Int,
    val teaTypeId: Int,
    val name: String,
    val description: String
)
