package com.aureapubishing.teaApp.data.repository

import com.aureapubishing.teaApp.data.mapper.toDomain
import com.aureapubishing.teaApp.data.remote.api.FavoritesApiService
import com.aureapubishing.teaApp.data.remote.dto.AddFavoriteRequestDto
import com.aureapubishing.teaApp.domain.model.Favorite
import com.aureapubishing.teaApp.domain.model.FavoriteKey
import com.aureapubishing.teaApp.domain.repository.FavoritesRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoritesRepositoryImpl @Inject constructor(
    private val api: FavoritesApiService
) : FavoritesRepository {

    private val _favorites = MutableStateFlow<List<Favorite>>(emptyList())
    override val favorites: StateFlow<List<Favorite>> = _favorites.asStateFlow()

    // Las escrituras van una detrás de otra: un "marcar y desmarcar" rápido
    // llega al backend en el mismo orden.
    private val writeMutex = Mutex()

    // Sirven para descartar una descarga "vieja": si mientras se descargaba
    // hubo un cambio local (o un cierre de sesión), no se pisa la lista.
    private val pendingWrites = AtomicInteger(0)
    private val changeCounter = AtomicInteger(0)

    private val hasLoaded = AtomicBoolean(false)
    private val isRefreshing = AtomicBoolean(false)

    override suspend fun refresh(force: Boolean) {
        if (!force && hasLoaded.get()) return
        if (!isRefreshing.compareAndSet(false, true)) return

        try {
            val changesAtStart = changeCounter.get()

            val remote = api.getFavorites().data.mapNotNull { it.toDomain() }

            if (pendingWrites.get() == 0 && changeCounter.get() == changesAtStart) {
                _favorites.value = remote
                hasLoaded.set(true)
            }
        } finally {
            isRefreshing.set(false)
        }
    }

    override suspend fun add(favorite: Favorite) {
        if (_favorites.value.any { it.key == favorite.key }) return

        changeCounter.incrementAndGet()
        pendingWrites.incrementAndGet()
        _favorites.update { listOf(favorite) + it }

        try {
            // NonCancellable: si el usuario sale de la pantalla a mitad de la
            // petición, no se deja el estado local a medias.
            withContext(NonCancellable) {
                writeMutex.withLock {
                    api.addFavorite(
                        AddFavoriteRequestDto(
                            type = favorite.type.apiValue,
                            itemId = favorite.id
                        )
                    )
                }
            }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            changeCounter.incrementAndGet()
            _favorites.update { list -> list.filterNot { it.key == favorite.key } }
            throw exception
        } finally {
            pendingWrites.decrementAndGet()
        }
    }

    override suspend fun remove(key: FavoriteKey) {
        val snapshot = _favorites.value
        val index = snapshot.indexOfFirst { it.key == key }
        if (index < 0) return
        val removed = snapshot[index]

        changeCounter.incrementAndGet()
        pendingWrites.incrementAndGet()
        _favorites.update { list -> list.filterNot { it.key == key } }

        try {
            withContext(NonCancellable) {
                writeMutex.withLock {
                    api.removeFavorite(
                        type = key.type.apiValue,
                        id = key.id
                    )
                }
            }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            changeCounter.incrementAndGet()
            // Se devuelve a su posición original.
            _favorites.update { list ->
                if (list.any { it.key == key }) {
                    list
                } else {
                    list.toMutableList().apply {
                        add(index.coerceAtMost(size), removed)
                    }
                }
            }
            throw exception
        } finally {
            pendingWrites.decrementAndGet()
        }
    }

    override fun clear() {
        changeCounter.incrementAndGet()
        hasLoaded.set(false)
        _favorites.value = emptyList()
    }
}