package com.aureapubishing.teaApp.data.local.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionPreparationEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionStoreListingEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsBenefitCrossRef
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionsTastingNoteCrossRef

data class InfusionWithRelations(
    @Embedded
    val infusion: InfusionEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "code",
        associateBy = Junction(
            value = InfusionsBenefitCrossRef::class,
            parentColumn = "infusionId",
            entityColumn = "benefitCode"
        )
    )
    val benefits: List<BenefitEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "code",
        associateBy = Junction(
            value = InfusionsTastingNoteCrossRef::class,
            parentColumn = "infusionId",
            entityColumn = "tastingNoteCode"
        )
    )
    val tastingNotes: List<TastingNoteEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "infusionId"
    )
    val preparations: List<InfusionPreparationEntity>,

    @Relation(
        parentColumn = "id",
        entityColumn = "infusionId"
    )
    val stores: List<InfusionStoreListingEntity>
)
