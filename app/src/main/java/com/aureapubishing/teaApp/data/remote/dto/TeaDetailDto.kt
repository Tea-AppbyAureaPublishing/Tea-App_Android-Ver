package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TeaDetailDto(
    val id: Int,
    val name: String,
    val description: String,
    val type: TeaTypeDto,
    val benefits: List<TeaBenefitDto>,
    val tastingNotes: List<TeaTastingNoteDto>,
    val preparations: List<PreparationDto>,
    val stores: List<TeaStoreDto>
)