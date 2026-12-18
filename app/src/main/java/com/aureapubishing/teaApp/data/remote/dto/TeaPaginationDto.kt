package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaPaginationDto(
    val page: Int,
    val limit: Int,
    val total: Int,
    val totalPages: Int
)