package com.aureapubishing.teaApp.data.local.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.PreparationEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.data.local.entity.TeaBenefitCrossRef
import com.aureapubishing.teaApp.data.local.entity.TeaEntity
import com.aureapubishing.teaApp.data.local.entity.TeaStoreListingEntity
import com.aureapubishing.teaApp.data.local.entity.TeaTastingNoteCrossRef
import com.aureapubishing.teaApp.data.local.entity.TeaTypeEntity

data class TeaWithRelations(

    @Embedded
    val tea: TeaEntity,

    @Relation(
        parentColumn = "teaTypeId",
        entityColumn = "id"
    )
    val type: TeaTypeEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "code",
        associateBy = Junction(
            value = TeaBenefitCrossRef::class,
            parentColumn = "teaId",
            entityColumn = "benefitCode"
        )
    )
    val benefits: List<BenefitEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "code",
        associateBy = Junction(
            value = TeaTastingNoteCrossRef::class,
            parentColumn = "teaId",
            entityColumn = "tastingNoteCode"
        )
    )
    val tastingNotes: List<TastingNoteEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "teaId"
    )
    val preparations: List<PreparationEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "teaId"
    )
    val stores: List<TeaStoreListingEntity>
)
