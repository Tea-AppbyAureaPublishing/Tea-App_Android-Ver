package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.remote.api.CatalogApiService
import com.aureapubishing.teaApp.data.remote.api.PersonalTeaApiService
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaCreateRequestDto
import com.aureapubishing.teaApp.data.remote.dto.PersonalTeaDto
import com.aureapubishing.teaApp.domain.model.PersonalTea
import com.aureapubishing.teaApp.domain.model.PersonalTeaOption
import com.aureapubishing.teaApp.domain.model.PersonalTeaType
import com.aureapubishing.teaApp.domain.repository.PersonalTeaRepository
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

    override suspend fun getMine(): List<PersonalTea> {
        // Con esto se espera que siempre vaya bien, ahora getPersonalTeas devuelve una respuesta
        //   personalTeaApi.getPersonalTeas().data.map { it.toDomain() }
        val response = personalTeaApi.getPersonalTeas()
        return if (response.isSuccessful) {
            val teas = response.body()!!
            teas.data.map {
                it.toDomain()
            }
        } else {
            // Esto sigue estando mal por que lo ideal es que vuestro tipo de vuelta sea
            // Result<List<PersonalTea>>
            listOf()
        }
    }

    private fun PersonalTeaDto.toDomain() = PersonalTea(
        id = id,
        name = name,
        type = PersonalTeaType.valueOf(type),
        description = description
    )
}
