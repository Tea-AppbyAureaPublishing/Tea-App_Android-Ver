package com.aureapubishing.teaApp.domain.model

import java.text.Normalizer

private val DIACRITICS = Regex("\\p{M}+")

// Minúsculas y sin tildes, para que "te" encuentre "Té" y "manzanilla" a "Manzanilla".
internal fun String.normalizedForSearch(): String =
    Normalizer.normalize(trim().lowercase(), Normalizer.Form.NFD)
        .replace(DIACRITICS, "")

fun List<Infusion>.filterBy(
    query: String,
    benefitCodes: Set<String>,
    tastingNoteCodes: Set<String>
): List<Infusion> {
    val q = query.normalizedForSearch()

    fun matchCount(infusion: Infusion): Int =
        infusion.benefits.count { it.code in benefitCodes } +
                infusion.tastingNotes.count { it.code in tastingNoteCodes }

    return asSequence()
        .filter { infusion ->
            q.isEmpty() ||
                    infusion.name.normalizedForSearch().contains(q) ||
                    infusion.botanicalName?.normalizedForSearch()?.contains(q) == true
        }
        .filter { infusion ->
            benefitCodes.isEmpty() || infusion.benefits.any { it.code in benefitCodes }
        }
        .filter { infusion ->
            tastingNoteCodes.isEmpty() || infusion.tastingNotes.any { it.code in tastingNoteCodes }
        }
        .sortedWith(
            compareByDescending<Infusion> { matchCount(it) }
                .thenBy { it.name.normalizedForSearch() }
        )
        .toList()
}
