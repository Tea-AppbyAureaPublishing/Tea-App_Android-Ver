package com.aureapubishing.teaApp.data.mapper

import com.aureapubishing.teaApp.data.local.entity.*
import com.aureapubishing.teaApp.data.remote.dto.*

fun TeaTypeDto.toEntity(): TeaTypeEntity {
    return TeaTypeEntity(
        id = id,
        name = name,
        description = null
    )
}

fun TeaBenefitDto.toEntity(): BenefitEntity {
    return BenefitEntity(
        code = code,
        serverId = null,
        label = label
    )
}

fun TeaTastingNoteDto.toEntity(): TastingNoteEntity {
    return TastingNoteEntity(
        code = code,
        serverId = null,
        label = label
    )
}

fun TeaListItemDto.toTeaEntity(): TeaEntity {
    return TeaEntity(
        id = id,
        teaTypeId = type.id,
        name = name,
        description = description
    )
}

fun TeaDetailDto.toTeaEntity(): TeaEntity {
    return TeaEntity(
        id = id,
        teaTypeId = type.id,
        name = name,
        description = description
    )
}

fun PreparationDto.toEntity(teaId: Int): PreparationEntity {
    return PreparationEntity(
        id = id,
        teaId = teaId,
        name = name,
        method = method,
        temperature = temperature,
        time = time,
        quantity = quantity,
        instructions = instructions,
        isPrimary = isPrimary
    )
}

fun PreparationToolDto.toEntity(): PreparationToolEntity {
    return PreparationToolEntity(
        id = id,
        name = name,
        description = description
    )
}

fun PreparationDto.toToolRelations(): List<PreparationToolCrossRef> {
    return tools.map { tool ->
        PreparationToolCrossRef(
            preparationId = id,
            toolId = tool.id
        )
    }
}

fun TeaStoreDto.toEntity(teaId: Int): TeaStoreListingEntity {
    return TeaStoreListingEntity(
        id = id,
        teaId = teaId,
        name = name,
        websiteUrl = websiteUrl,
        productUrl = productUrl,
        price = price,
        currency = currency,
        checkedAt = checkedAt
    )
}
