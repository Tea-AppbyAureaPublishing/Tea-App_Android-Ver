package com.aureapubishing.teaApp.data.local.database

import com.aureapubishing.teaApp.data.local.entity.BenefitEntity
import com.aureapubishing.teaApp.data.local.entity.TastingNoteEntity

object CatalogSeed {

    val benefits = listOf(
        BenefitEntity("animo", null, "Estado de Ánimo"),
        BenefitEntity("mental", null, "Fatiga Mental"),
        BenefitEntity("gripe", null, "Congestión y Resfriado"),
        BenefitEntity("circulacion", null, "Circulación"),
        BenefitEntity("detox", null, "Detox"),
        BenefitEntity("antioxidante", null, "Antioxidante"),
        BenefitEntity("peso", null, "Control de Peso"),
        BenefitEntity("digestivo", null, "Sistema Digestivo"),
        BenefitEntity("energia", null, "Energía"),
        BenefitEntity("articular", null, "Inflamación Articular"),
        BenefitEntity("inmune", null, "Sistema Inmune"),
        BenefitEntity("relajante", null, "Relajación"),
        BenefitEntity("diuretico", null, "Diurético"),
        BenefitEntity("tos", null, "Tos"),
        BenefitEntity("sueno", null, "Descanso y Sueño"),
        BenefitEntity("menstrual", null, "Bienestar Menstrual"),
        BenefitEntity("apetito", null, "Apetito"),
        BenefitEntity("sudoracion", null, "Sudoración")
    )

    val tastingNotes = listOf(
        TastingNoteEntity("hyf", null, "Herbal y Floral"),
        TastingNoteEntity("dulce", null, "Dulce"),
        TastingNoteEntity("afrutado", null, "Afrutado"),
        TastingNoteEntity("secos", null, "Frutos Secos"),
        TastingNoteEntity("umami", null, "Umami y Marino"),
        TastingNoteEntity("fresco", null, "Fresco"),
        TastingNoteEntity("lacteo", null, "Lácteo"),
        TastingNoteEntity("terroso", null, "Terroso"),
        TastingNoteEntity("robusto", null, "Robusto"),
        TastingNoteEntity("madera", null, "Madera"),
        TastingNoteEntity("citrico", null, "Cítrico"),
        TastingNoteEntity("especiado", null, "Especiado"),
        TastingNoteEntity("acido", null, "Ácido"),
        TastingNoteEntity("cacao", null, "Cacao"),
        TastingNoteEntity("cremoso", null, "Cremoso"),
        TastingNoteEntity("balsamico", null, "Balsámico"),
        TastingNoteEntity("anisado", null, "Anisado"),
        TastingNoteEntity("tostado", null, "Tostado"),
        TastingNoteEntity("maltoso", null, "Maltoso")
    )
}
