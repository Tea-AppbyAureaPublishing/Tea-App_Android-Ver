package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "preparation_tools",
    indices = [
        Index(value = ["name"], unique = true)
    ]
)
data class PreparationToolEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?
)
