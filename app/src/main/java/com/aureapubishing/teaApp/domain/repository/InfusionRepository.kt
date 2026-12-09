package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Infusion

interface InfusionRepository {

    suspend fun getInfusions(): List<Infusion>
}
