package com.aureapubishing.teaApp.domain.model

enum class PersonalTeaType(val apiValue: String, val label: String) {
    TEA("TEA", "Té"),
    INFUSION("INFUSION", "Infusión")
}

data class PersonalTea(
    val id: Int,
    val name: String,
    val type: PersonalTeaType,
    val description: String? = null,
    val benefits: List<String> = emptyList(),
    val tastingNotes: List<String> = emptyList(),
    val preparations: List<Preparation> = emptyList()
)

data class PersonalTeaOption(
    val id: Int,
    val label: String
)
