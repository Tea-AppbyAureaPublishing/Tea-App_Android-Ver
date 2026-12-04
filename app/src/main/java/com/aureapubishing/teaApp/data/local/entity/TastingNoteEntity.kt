package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasting_notes")
data class TastingNoteEntity(
    @PrimaryKey
    val code: String,
    val serverId: Int?,
    val label: String
)
