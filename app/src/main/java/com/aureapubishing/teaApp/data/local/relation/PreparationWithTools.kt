package com.aureapubishing.teaApp.data.local.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.aureapubishing.teaApp.data.local.entity.PreparationEntity
import com.aureapubishing.teaApp.data.local.entity.PreparationToolCrossRef
import com.aureapubishing.teaApp.data.local.entity.PreparationToolEntity

data class PreparationWithTools(

    @Embedded
    val preparation: PreparationEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = PreparationToolCrossRef::class,
            parentColumn = "preparationId",
            entityColumn = "toolId"
        )
    )
    val tools: List<PreparationToolEntity>
)
