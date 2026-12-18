package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PreparationDto(
    val id: Int,
    val name: String,
    val method: String? = null,
    val temperature: String,
    val time: String,
    val quantity: String,
    val instructions: String? = null,
    val isPrimary: Boolean,
    val tools: List<PreparationToolDto> = emptyList()
)