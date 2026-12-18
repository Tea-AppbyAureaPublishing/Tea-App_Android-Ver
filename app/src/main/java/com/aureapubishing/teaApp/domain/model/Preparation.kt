package com.aureapubishing.teaApp.domain.model

data class Preparation(
    val id: Int,
    val name: String,
    val method: String?,
    val temperature: String,
    val time: String,
    val quantity: String,
    val instructions: String?,
    val isPrimary: Boolean,
    val tools: List<PreparationTool>
)
