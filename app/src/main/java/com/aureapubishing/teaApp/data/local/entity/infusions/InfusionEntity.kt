
package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "infusions",
    indices = [
        Index(value = ["name"], unique = true)
    ]
)
data class InfusionEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?,
    val botanicalName: String?,
    val safetyNotes: String?
)
