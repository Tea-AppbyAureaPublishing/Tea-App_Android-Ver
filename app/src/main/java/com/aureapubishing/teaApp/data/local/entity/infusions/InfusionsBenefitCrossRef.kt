package com.aureapubishing.teaApp.data.local.entity.infusions

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import com.aureapubishing.teaApp.data.local.entity.BenefitEntity

@Entity(
    tableName = "infusions_benefits",
    primaryKeys = ["infusionId", "benefitCode"],
    foreignKeys = [
        ForeignKey(
            entity = InfusionEntity::class,
            parentColumns = ["id"],
            childColumns = ["infusionId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BenefitEntity::class,
            parentColumns = ["code"],
            childColumns = ["benefitCode"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["benefitCode"])
    ]
)
data class InfusionsBenefitCrossRef(
    val infusionId: Int,
    val benefitCode: String
)
