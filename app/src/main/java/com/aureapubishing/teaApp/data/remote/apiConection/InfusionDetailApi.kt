
package com.aureapubishing.teaApp.data.remote.apiConection

import kotlinx.serialization.Serializable

@Serializable
data class InfusionDetailResponse(
    val data: InfusionDetailApi
)

@Serializable
data class InfusionDetailApi(
    val id: Int,
    val name: String,
    val botanicalName: String? = null,
    val plantPart: String? = null,
    val plantParts: List<String> = emptyList(),
    val category: String? = null,
    val description: String? = null,
    val safetyNotes: String? = null,
    val benefits: List<TagDto> = emptyList(),
    val tastingNotes: List<TagDto> = emptyList(),
    val preparations: List<PreparationDto> = emptyList()
)

@Serializable
data class PreparationDto(
    val name: String? = null,
    val description: String? = null
)
