package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

// GET /api/favorites -> { data: [ ... ] }
@Serializable
data class FavoritesResponseDto(
    val data: List<FavoriteDto>
)

@Serializable
data class FavoriteDto(
    val id: Int,
    val type: String,
    val name: String,
    val description: String? = null,
    val teaType: FavoriteTeaTypeDto? = null,
    val botanicalName: String? = null,
    val plantParts: List<String> = emptyList(),
    val safetyNotes: String? = null,
    val createdAt: String? = null
)

@Serializable
data class FavoriteTeaTypeDto(
    val id: Int,
    val name: String
)

// POST /api/favorites
@Serializable
data class AddFavoriteRequestDto(
    val type: String,
    val itemId: Int
)

@Serializable
data class AddFavoriteResponseDto(
    val message: String,
    val data: FavoriteDto
)

// DELETE /api/favorites/:type/:id
@Serializable
data class RemoveFavoriteResponseDto(
    val message: String,
    val data: RemoveFavoriteResultDto
)

@Serializable
data class RemoveFavoriteResultDto(
    val deleted: Boolean
)