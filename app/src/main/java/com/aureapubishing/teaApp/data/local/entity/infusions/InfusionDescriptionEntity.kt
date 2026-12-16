package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "infusions_description")
data class InfusionDescriptionEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?
)