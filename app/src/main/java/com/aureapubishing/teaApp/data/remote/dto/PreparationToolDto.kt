package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PreparationToolDto(
    val id: Int,
    val name: String,
    val description: String? = null
)