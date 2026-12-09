package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaTypeDto(
    val id: Int,
    val name: String
)