package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.data.remote.api.PersonalTeaApiService
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaDto
import com.aureapubishing.teaApp.domain.model.PersonalTea
import com.aureapubishing.teaApp.domain.model.PersonalTeaOption
import com.aureapubishing.teaApp.domain.model.PersonalTeaType
import com.aureapubishing.teaApp.domain.repository.PersonalTeaRepository
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaPreparationResponseDto
import com.aureapubishing.teaApp.domain.model.Preparation
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PersonalTeaRepositoryImpl @Inject constructor(
    private val personalTeaApi: PersonalTeaApiService,
    private val catalogApi: CatalogApiService
) : PersonalTeaRepository {

    override suspend fun getBenefits(): List<PersonalTeaOption> =
        catalogApi.getBenefits().data.map { PersonalTeaOption(it.id, it.label) }

    override suspend fun getTastingNotes(): List<PersonalTeaOption> =
        catalogApi.getTastingNotes().data.map { PersonalTeaOption(it.id, it.label) }

    override suspend fun create(
        request: PersonalTeaCreateRequestDto
    ): PersonalTea =
        personalTeaApi.createPersonalTea(request).data.toDomain()

    override suspend fun getMine(): List<PersonalTea> =
        personalTeaApi.getPersonalTeas().data.map { it.toDomain() }

    override suspend fun getById(id: Int): PersonalTea =
        personalTeaApi.getPersonalTea(id).data.toDomain()

    private fun PersonalTeaDto.toDomain() = PersonalTea(
        id = id,
        name = name,
        type = PersonalTeaType.entries.firstOrNull {
            it.apiValue.equals(type, ignoreCase = true)
        } ?: PersonalTeaType.TEA,
        description = description,
        benefits = benefits.map { it.benefit.label },
        tastingNotes = tastingNotes.map { it.tastingNote.label },
        preparations = preparations.map { it.toDomain() }
    )

    private fun PersonalTeaPreparationResponseDto.toDomain() = Preparation(
        id = id,
        name = name,
        method = method,
        temperature = temperature ?: "",
        time = time ?: "",
        quantity = quantity ?: "",
        instructions = instructions,
        isPrimary = false,
        tools = emptyList()
    )
}
