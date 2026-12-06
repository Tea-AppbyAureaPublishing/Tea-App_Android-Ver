package com.aureapubishing.teaApp.domain.model

data class Tea(
    val id: Int,
    val name: String,
    val description: String,
    val type: TeaType,
    val benefits: List<Benefit>,
    val tastingNotes: List<TastingNote>,
    val preparations: List<Preparation>,
    val stores: List<TeaStore>
)
