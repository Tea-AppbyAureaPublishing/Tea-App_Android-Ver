package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "tea_tasting_notes",
    primaryKeys = ["teaId", "tastingNoteCode"],
    foreignKeys = [
        ForeignKey(
            entity = TeaEntity::class,
            parentColumns = ["id"],
            childColumns = ["teaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = TastingNoteEntity::class,
            parentColumns = ["code"],
            childColumns = ["tastingNoteCode"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["tastingNoteCode"])
    ]
)
data class TeaTastingNoteCrossRef(
    val teaId: Int,
    val tastingNoteCode: String
)
