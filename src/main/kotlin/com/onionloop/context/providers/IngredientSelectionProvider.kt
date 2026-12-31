package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.discovery.*
import com.onionloop.knowledge.CulinaryFunction.*
import com.onionloop.model.Ingredient

internal fun ContextRequest.selectIngredients(out: ContextResponse) = with(out) {
    val explicit = settings.functions("functions")
    val wanted = explicit.ifEmpty {
        val roles = priorities.flatMap { it.roles }.toSet().ifEmpty {
            setOf(PROTEIN, FIBRE, CARBOHYDRATE, UMAMI, CRUNCH, FRESHNESS, FRAGRANCE)
        }
        roles - state.roles
    }
    val slots = settings.number("maxIngredients")?.minus(state.allItems.size)
    slots?.let { fields["remainingIngredientSlots"] = it.coerceAtLeast(0) }
    val prep = state.foods.sumOf { it.prepMinutes }
    val budget = if (state.plan == null) {
        listOfNotNull(settings.number("maxActiveMinutes"), settings.number("maxElapsedMinutes")).minOrNull()?.minus(prep)
    } else null
    val maxPrep = minOf(settings.number("maxPrepMinutes") ?: Int.MAX_VALUE, budget ?: Int.MAX_VALUE)
    if (state.foods.isNotEmpty()) fields["presentFunctions"] = state.roles
    fields["wantedFunctions"] = wanted
    if (wanted.isEmpty() || slots != null && slots <= 0) return@with
    val matches = filter.foods(candidates(wanted, state.allItems + settings.excluded, maxPrep))
    if (matches.isEmpty()) gaps += "No catalog matches within the remaining preparation budget and exclusions."
    if (ContextPriority.NUTRITION in priorities) {
        gaps += "Nutrition roles are qualitative. Use REVIEW_RECIPE with measured portions to check targets."
    }
    val options = if (explicit.isEmpty() && priorities.isEmpty()) diverse(matches, wanted, limit)
        else matches.take(limit)
    fields["alternatives"] = options.map { food ->
        val entry = food.item.entry as Ingredient
        precautions += "${entry.name}: ${entry.precautions}"
        mapOf("ingredient" to food.item.ref, "adds" to food.functions.intersect(wanted),
            "prepMinutes" to food.prepMinutes, "typicalQuantity" to entry.typicalQuantity)
    }
}
