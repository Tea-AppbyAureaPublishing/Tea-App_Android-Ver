package com.aureapubishing.teaApp.domain.model

data class Infusion(
    val id: Int,
    val name: String,
    val description: String,
    val botanicalName: String?,
    val plantParts: List<String>,
    val safetyNotes: String?,
    val benefits: List<Benefit>,
    val tastingNotes: List<TastingNote>,
    val preparations: List<Preparation> = emptyList()
)
