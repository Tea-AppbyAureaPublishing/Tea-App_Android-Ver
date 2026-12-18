package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PersonalTeaCreateRequestDto(
    val name: String,
    val type: String,
    val description: String? = null,
    val benefitIds: List<Int> = emptyList(),
    val tastingNoteIds: List<Int> = emptyList(),
    val preparations: List<PersonalTeaPreparationRequestDto> = emptyList()
)

@Serializable
data class PersonalTeaPreparationRequestDto(
    val name: String,
    val method: String? = null,
    val temperature: String? = null,
    val time: String? = null,
    val quantity: String? = null,
    val instructions: String? = null
)

@Serializable
data class PersonalTeaDto(
    val id: Int,
    val name: String,
    val type: String,
    val description: String? = null,
    val benefits: List<PersonalTeaBenefitDto> = emptyList(),
    val tastingNotes: List<PersonalTeaTastingNoteDto> = emptyList(),
    val preparations: List<PersonalTeaPreparationResponseDto> = emptyList()
)

@Serializable
data class PersonalTeaBenefitDto(
    val benefit: BenefitDto
)

@Serializable
data class PersonalTeaTastingNoteDto(
    val tastingNote: TastingNoteDto
)

@Serializable
data class PersonalTeaPreparationResponseDto(
    val id: Int,
    val name: String,
    val method: String? = null,
    val temperature: String? = null,
    val time: String? = null,
    val quantity: String? = null,
    val instructions: String? = null
)

@Serializable
data class PersonalTeaCreateResponseDto(
    val message: String,
    val data: PersonalTeaDto
)
