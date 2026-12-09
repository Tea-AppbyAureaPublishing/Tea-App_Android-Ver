package com.aureapubishing.teaApp.data.mapper

import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity
import com.aureapubishing.teaApp.data.local.entity.TeaTypeEntity
import com.aureapubishing.teaApp.data.local.entity.TeaStoreListingEntity
import com.aureapubishing.teaApp.data.local.relation.TeaWithRelations
import com.aureapubishing.teaApp.data.remote.dto.TeaListItemDto
import com.aureapubishing.teaApp.data.remote.dto.TeaDetailDto
import com.aureapubishing.teaApp.data.remote.dto.TeaTypeDto
import com.aureapubishing.teaApp.data.remote.dto.TeaBenefitDto
import com.aureapubishing.teaApp.data.remote.dto.TeaTastingNoteDto
import com.aureapubishing.teaApp.data.remote.dto.TeaStoreDto
import com.aureapubishing.teaApp.data.local.relation.PreparationWithTools
import com.aureapubishing.teaApp.domain.model.Tea
import com.aureapubishing.teaApp.domain.model.TeaType
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.model.TeaStore

fun TeaListItemDto.toDomain(): Tea {
    return Tea(
        id = id,
        name = name,
        description = description,
        type = type.toDomain(),
        benefits = benefits.map { it.toDomain() },
        tastingNotes = tastingNotes.map { it.toDomain() },
        preparations = preparations.map { it.toDomain() },
        stores = emptyList()
    )
}

fun TeaDetailDto.toDomain(): Tea {
    return Tea(
        id = id,
        name = name,
        description = description,
        type = type.toDomain(),
        benefits = benefits.map { it.toDomain() },
        tastingNotes = tastingNotes.map { it.toDomain() },
        preparations = preparations.map { it.toDomain() },
        stores = stores.map { it.toDomain() }
    )
}

fun TeaTypeDto.toDomain(): TeaType {
    return TeaType(
        id = id,
        name = name
    )
}

fun TeaBenefitDto.toDomain(): Benefit {
    return Benefit(
        code = code,
        label = label
    )
}

fun TeaTastingNoteDto.toDomain(): TastingNote {
    return TastingNote(
        code = code,
        label = label
    )
}

fun TeaStoreDto.toDomain(): TeaStore {
    return TeaStore(
        id = id,
        name = name,
        websiteUrl = websiteUrl,
        productUrl = productUrl,
        price = price,
        currency = currency,
        checkedAt = checkedAt
    )
}

// Conversiones desde Room

fun TeaTypeEntity.toDomain(): TeaType {
    return TeaType(
        id = id,
        name = name
    )
}

fun BenefitEntity.toDomain(): Benefit {
    return Benefit(
        code = code,
        label = label
    )
}

fun TastingNoteEntity.toDomain(): TastingNote {
    return TastingNote(
        code = code,
        label = label
    )
}

fun TeaStoreListingEntity.toDomain(): TeaStore {
    return TeaStore(
        id = id,
        name = name,
        websiteUrl = websiteUrl,
        productUrl = productUrl,
        price = price,
        currency = currency,
        checkedAt = checkedAt
    )
}

fun TeaWithRelations.toDomain(
    preparationsWithTools: List<PreparationWithTools>
): Tea {
    return Tea(
        id = tea.id,
        name = tea.name,
        description = tea.description,
        type = type.toDomain(),
        benefits = benefits.map { it.toDomain() },
        tastingNotes = tastingNotes.map { it.toDomain() },
        preparations = preparationsWithTools.map { it.toDomain() },
        stores = stores.map { it.toDomain() }
    )
}

fun TeaWithRelations.toDomain(): Tea {
    return Tea(
        id = tea.id,
        name = tea.name,
        description = tea.description,
        type = type.toDomain(),
        benefits = benefits.map { it.toDomain() },
        tastingNotes = tastingNotes.map { it.toDomain() },
        preparations = preparations.map { it.toDomain() },
        stores = stores.map { it.toDomain() }
    )
}

