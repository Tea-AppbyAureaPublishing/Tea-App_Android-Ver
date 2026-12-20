package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.domain.model.PersonalTea
import com.aureapubishing.teaApp.domain.model.PersonalTeaOption

interface PersonalTeaRepository {
    suspend fun getBenefits(): List<PersonalTeaOption>
    suspend fun getTastingNotes(): List<PersonalTeaOption>
    suspend fun create(request: PersonalTeaCreateRequestDto): PersonalTea
    suspend fun getMine(): List<PersonalTea>
    suspend fun getById(id: Int): PersonalTea
}
