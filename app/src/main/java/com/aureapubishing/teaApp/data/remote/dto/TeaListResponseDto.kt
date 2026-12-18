package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaListResponseDto(
    val data: List<TeaListItemDto>,
    val pagination: TeaPaginationDto
)