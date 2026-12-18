package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "preparation_tool_links",
    primaryKeys = ["preparationId", "toolId"],
    foreignKeys = [
        ForeignKey(
            entity = PreparationEntity::class,
            parentColumns = ["id"],
            childColumns = ["preparationId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = PreparationToolEntity::class,
            parentColumns = ["id"],
            childColumns = ["toolId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["toolId"])
    ]
)
data class PreparationToolCrossRef(
    val preparationId: Int,
    val toolId: Int
)
