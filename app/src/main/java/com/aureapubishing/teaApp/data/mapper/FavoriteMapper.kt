package com.aureapubishing.teaApp.data.mapper

import com.aureapubishing.teaApp.data.remote.dto.FavoriteDto
import com.aureapubishing.teaApp.domain.model.Favorite
import com.aureapubishing.teaApp.domain.model.FavoriteType
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.model.Tea

// Un tipo desconocido (por ejemplo, uno futuro del backend) se ignora.
fun FavoriteDto.toDomain(): Favorite? {
    val favoriteType = FavoriteType.fromApi(type) ?: return null

    return Favorite(
        id = id,
        type = favoriteType,
        name = name,
        subtitle = when (favoriteType) {
            FavoriteType.TEA -> teaType?.name
            FavoriteType.INFUSION -> botanicalName
        },
        description = description.orEmpty()
    )
}

fun Infusion.toFavorite() = Favorite(
    id = id,
    type = FavoriteType.INFUSION,
    name = name,
    subtitle = botanicalName,
    description = description
)

fun Tea.toFavorite() = Favorite(
    id = id,
    type = FavoriteType.TEA,
    name = name,
    subtitle = null,
    description = description
)