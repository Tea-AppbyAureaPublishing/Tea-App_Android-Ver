package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity

@Entity(
    tableName = "infusion_tasting_notes",
    primaryKeys = ["infusionId", "tastingNoteCode"],
    foreignKeys = [
        ForeignKey(
            entity = InfusionEntity::class,
            parentColumns = ["id"],
            childColumns = ["infusionId"],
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
data class InfusionsTastingNoteCrossRef(
    val infusionId: Int,
    val tastingNoteCode: String
)
