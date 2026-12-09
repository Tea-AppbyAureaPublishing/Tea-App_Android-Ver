package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaTastingNoteDto(
    val code: String,
    val label: String
)