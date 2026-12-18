package com.aureapubishing.teaApp.data.remote.dto

import kotlinx.serialization.Serializable

// GET /api/infusions/{id}: el backend devuelve la ficha directamente,
// SIN el envoltorio { "data": ... } que usa el listado.
typealias InfusionDetailApi = InfusionApi

// Preparación tal y como la devuelve el backend.
@Serializable
data class PreparationApi(
    val id: Int,
    val name: String? = null,
    val method: String? = null,
    val temperature: String? = null,
    val time: String? = null,
    val quantity: String? = null,
    val instructions: String? = null,
    val isPrimary: Boolean = false
)
