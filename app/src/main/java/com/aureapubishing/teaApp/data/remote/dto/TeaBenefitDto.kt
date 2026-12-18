package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaBenefitDto(
    val code: String,
    val label: String
)