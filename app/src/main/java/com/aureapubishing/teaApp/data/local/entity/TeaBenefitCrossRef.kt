package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "tea_benefits",
    primaryKeys = ["teaId", "benefitCode"],
    foreignKeys = [
        ForeignKey(
            entity = TeaEntity::class,
            parentColumns = ["id"],
            childColumns = ["teaId"],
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
data class TeaBenefitCrossRef(
    val teaId: Int,
    val benefitCode: String
)
