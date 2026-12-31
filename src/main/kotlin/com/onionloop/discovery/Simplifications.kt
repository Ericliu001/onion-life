package com.onionloop.discovery

import com.onionloop.knowledge.*
import com.onionloop.knowledge.CulinaryFunction.*

internal fun simplifications(foods: List<IngredientKnowledge>, settings: Settings) = buildList {
    val roles = foods.flatMap { it.functions }.toSet()
    for (function in listOf(SALTINESS, ACIDITY, SWEETNESS, PUNGENCY)) {
        val sources = foods.filter { function in it.functions }
        if (sources.size > 1) add("${sources.joinToString { it.item.entry.name }} share $function. Check amounts before adding more and preserve their other roles.")
    }
    val accents = roles.intersect(setOf(ACIDITY, FRESHNESS, FRAGRANCE, CRUNCH, SALTINESS, PUNGENCY, UMAMI))
    val alternative = candidates(accents, foods.map { it.item } + settings.excluded,
        settings.number("maxPrepMinutes") ?: 2).firstOrNull { candidate ->
        val shared = accents.intersect(candidate.functions)
        shared.size >= 2 && foods.none { it.functions.containsAll(shared) }
    }
    if (alternative != null) add("For ${accents.intersect(alternative.functions)}, consider ${alternative.item.ref} instead of separate accents. Check taste, allergens and other roles first.")
}
