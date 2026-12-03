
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
    val benefits: List<TagApi> = emptyList(),
    val tastingNotes: List<TagApi> = emptyList(),
    val preparations: List<PreparationApi> = emptyList()
)

@Serializable
data class PreparationApi(
    val name: String? = null,
    val description: String? = null
)
