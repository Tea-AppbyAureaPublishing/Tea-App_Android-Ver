package com.aureapubishing.teaApp.domain.model

enum class PersonalTeaType(val apiValue: String, val label: String) {
    TEA("TEA", "Té"),
    INFUSION("INFUSION", "Infusión")
}

data class PersonalTea(
    val id: Int,
    val name: String,
    val type: PersonalTeaType,
    val description: String? = null
)

data class PersonalTeaOption(
    val id: Int,
    val label: String
)
