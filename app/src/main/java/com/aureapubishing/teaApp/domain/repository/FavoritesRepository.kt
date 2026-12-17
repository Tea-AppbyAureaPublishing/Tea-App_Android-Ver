package com.aureapubishing.teaApp.domain.repository

import com.aureapubishing.teaApp.domain.model.Favorite
import com.aureapubishing.teaApp.domain.model.FavoriteKey
import kotlinx.coroutines.flow.StateFlow

interface FavoritesRepository {

    // Fuente única de verdad: tarjetas, detalles y pestaña Favoritos la observan.
    val favorites: StateFlow<List<Favorite>>

    // Descarga la lista del backend. Sin force, no repite si ya se cargó en esta sesión.
    suspend fun refresh(force: Boolean = false)

    // Actualiza la lista al instante y sincroniza con el backend.
    // Si el backend falla, revierte el cambio y relanza la excepción.
    suspend fun add(favorite: Favorite)
    suspend fun remove(key: FavoriteKey)

    // Se llama al cerrar sesión.
    fun clear()
}