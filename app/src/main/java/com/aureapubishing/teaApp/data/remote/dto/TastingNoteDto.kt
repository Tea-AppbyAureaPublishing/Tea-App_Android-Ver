package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TastingNoteDto(
    val id: Int,
    val code: String,
    val label: String
)
