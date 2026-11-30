package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class InfusionsResponse(
    val data: List<InfusionDto>,
    val pagination: PaginationDto? = null
)

@Serializable
data class PaginationDto(
    val page: Int,
    val limit: Int,
    val total: Int,
    val totalPages: Int
)

@Serializable
data class InfusionDto(
    val id: Int,
    val name: String,
    val botanicalName: String? = null,
    val plantPart: String? = null,
    val plantParts: List<String> = emptyList(),
    val category: String? = null,
    val benefits: List<TagDto> = emptyList(),
    val tastingNotes: List<TagDto> = emptyList()
)

@Serializable
data class TagDto(
    val code: String,
    val label: String
)