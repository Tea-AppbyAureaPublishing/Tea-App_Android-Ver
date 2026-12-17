package com.aureapubishing.teaApp.domain.model

// Solo los elementos del catálogo pueden ser favoritos.
// Los tés propios del usuario (PersonalTea) quedan fuera a propósito.
enum class FavoriteType(val apiValue: String) {
    TEA("tea"),
    INFUSION("infusion");

    companion object {
        fun fromApi(value: String): FavoriteType? =
            entries.firstOrNull { it.apiValue == value }
    }
}

// Un té y una infusión pueden compartir id, por eso la identidad es tipo + id.
data class FavoriteKey(
    val type: FavoriteType,
    val id: Int
)

data class Favorite(
    val id: Int,
    val type: FavoriteType,
    val name: String,
    // Tipo de té o nombre botánico, según corresponda.
    val subtitle: String?,
    val description: String
) {
    val key: FavoriteKey get() = FavoriteKey(type, id)
}