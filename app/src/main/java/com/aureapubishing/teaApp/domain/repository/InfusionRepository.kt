package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Infusion
import kotlinx.coroutines.flow.Flow

interface InfusionRepository {
    // Los repositorios deberian publicar flujos reactivos
    val infusions: Flow<List<Infusion>>
    suspend fun getInfusions(): List<Infusion>
}
