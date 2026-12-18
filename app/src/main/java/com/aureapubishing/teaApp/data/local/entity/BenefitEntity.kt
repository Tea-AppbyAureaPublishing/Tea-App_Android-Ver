package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "benefits")
data class BenefitEntity(
    @PrimaryKey
    val code: String,
    val serverId: Int?,
    val label: String
)
