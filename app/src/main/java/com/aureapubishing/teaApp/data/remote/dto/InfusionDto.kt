package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class InfusionsResponse(
    val data: List<InfusionApi>,
    val pagination: PaginationApi? = null
)

@Serializable
data class PaginationApi(
    val page: Int,
    val limit: Int,
    val total: Int,
    val totalPages: Int
)

// GET /api/infusions -> cada elemento de "data".
@Serializable
data class InfusionApi(
    val id: Int,
    val name: String,
    val description: String? = null,
    val botanicalName: String? = null,
    val plantParts: List<String> = emptyList(),
    val safetyNotes: String? = null,
    val benefits: List<TagApi> = emptyList(),
    val tastingNotes: List<TagApi> = emptyList(),
    val preparations: List<PreparationApi> = emptyList()
)

@Serializable
data class TagApi(
    val code: String,
    val label: String
)
