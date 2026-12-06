package com.aureapubishing.teaApp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tea_types")
data class TeaTypeEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?
)
