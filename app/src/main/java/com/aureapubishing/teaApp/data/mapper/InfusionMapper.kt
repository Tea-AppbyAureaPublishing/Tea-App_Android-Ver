
package com.aureapubishing.teaApp.data.mapper

import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionEntity
import com.aureapubishing.teaApp.data.local.entity.infusions.InfusionPreparationEntity
import com.aureapubishing.teaApp.data.local.relation.InfusionWithRelations
import com.aureapubishing.teaApp.data.remote.dto.InfusionApi
import com.aureapubishing.teaApp.data.remote.dto.TagApi
import com.aureapubishing.teaApp.data.remote.dto.PreparationApi
import com.aureapubishing.teaApp.domain.model.Infusion
import com.aureapubishing.teaApp.domain.model.Benefit
import com.aureapubishing.teaApp.domain.model.TastingNote
import com.aureapubishing.teaApp.domain.model.Preparation

// Conversiones desde la API

fun InfusionApi.toDomain(): Infusion {
    return Infusion(
        id = id,
        name = name,
        description = description.orEmpty(),
        botanicalName = botanicalName,
        plantParts = plantParts,
        safetyNotes = safetyNotes,
        benefits = benefits.map { it.toBenefit() },
        tastingNotes = tastingNotes.map { it.toTastingNote() },
        preparations = preparations.map { it.toDomain() }
    )
}

fun TagApi.toBenefit(): Benefit {
    return Benefit(
        code = code,
        label = label
    )
}

fun TagApi.toTastingNote(): TastingNote {
    return TastingNote(
        code = code,
        label = label
    )
}

fun PreparationApi.toDomain(): Preparation {
    return Preparation(
        id = id,
        name = name.orEmpty(),
        method = method,
        temperature = temperature.orEmpty(),
        time = time.orEmpty(),
        quantity = quantity.orEmpty(),
        instructions = instructions,
        isPrimary = isPrimary,
        tools = emptyList()
    )
}

// Conversiones desde Room

fun InfusionEntity.toDomain(): Infusion {
    return Infusion(
        id = id,
        name = name,
        description = description.orEmpty(),
        botanicalName = botanicalName,
        plantParts = emptyList(),
        safetyNotes = safetyNotes,
        benefits = emptyList(),
        tastingNotes = emptyList(),
        preparations = emptyList()
    )
}

fun InfusionPreparationEntity.toDomain(): Preparation {
    return Preparation(
        id = id,
        name = name,
        method = method,
        temperature = temperature,
        time = time,
        quantity = quantity,
        instructions = instructions,
        isPrimary = isPrimary,
        tools = emptyList()
    )
}

fun InfusionWithRelations.toDomain(): Infusion {
    return Infusion(
        id = infusion.id,
        name = infusion.name,
        description = infusion.description.orEmpty(),
        botanicalName = infusion.botanicalName,
        plantParts = emptyList(),
        safetyNotes = infusion.safetyNotes,
        benefits = benefits.map { it.toDomain() },
        tastingNotes = tastingNotes.map { it.toDomain() },
        preparations = preparations.map { it.toDomain() }
    )
}
