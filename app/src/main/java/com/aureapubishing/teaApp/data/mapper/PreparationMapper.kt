package com.aureapubishing.teaApp.data.mapper

import com.aureapubishing.teaApp.data.local.entity.PreparationEntity
import com.aureapubishing.teaApp.data.local.entity.PreparationToolEntity
import com.aureapubishing.teaApp.data.local.relation.PreparationWithTools
import com.aureapubishing.teaApp.data.remote.dto.PreparationDto
import com.aureapubishing.teaApp.data.remote.dto.PreparationToolDto
import com.aureapubishing.teaApp.domain.model.Preparation
import com.aureapubishing.teaApp.domain.model.PreparationTool

fun PreparationDto.toDomain(): Preparation {
    return Preparation(
        id = id,
        name = name,
        method = method,
        temperature = temperature,
        time = time,
        quantity = quantity,
        instructions = instructions,
        isPrimary = isPrimary,
        tools = tools.map { it.toDomain() }
    )
}

fun PreparationToolDto.toDomain(): PreparationTool {
    return PreparationTool(
        id = id,
        name = name,
        description = description
    )
}

fun PreparationEntity.toDomain(
    tools: List<PreparationTool> = emptyList()
): Preparation {
    return Preparation(
        id = id,
        name = name,
        method = method,
        temperature = temperature,
        time = time,
        quantity = quantity,
        instructions = instructions,
        isPrimary = isPrimary,
        tools = tools
    )
}

fun PreparationToolEntity.toDomain(): PreparationTool {
    return PreparationTool(
        id = id,
        name = name,
        description = description
    )
}

fun PreparationWithTools.toDomain(): Preparation {
    return preparation.toDomain(
        tools = tools.map { it.toDomain() }
    )
}
