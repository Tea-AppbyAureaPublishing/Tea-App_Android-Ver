package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PreparationApi(
    val id: Int,
    val name: String? = null,
    val method: String? = null,
    val temperature: String? = null,
    val time: String? = null,
    val quantity: String? = null,
    val instructions: String? = null,
    val isPrimary: Boolean = false
)
