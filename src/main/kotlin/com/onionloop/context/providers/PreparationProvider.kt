package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.knowledge.*
import com.onionloop.model.Ingredient
import com.onionloop.model.Technique

internal fun ContextRequest.planPreparation(out: ContextResponse) = with(out) {
    val chosen = state.techniques.filter { it in eligible }
    for (method in state.techniques - chosen.toSet()) {
        issues += "${method.name} does not match the requested ingredients, resources or filters"
    }
    fields["preparation"] = state.foods.map { food ->
        val entry = food.item.entry as Ingredient
        buildMap {
            put("ingredient", entry.name)
            put("prepare", entry.preparation)
            put("minutesPerServing", food.prepMinutes)
            val relevant = chosen.filter { food in state.foodsFor(it) }
            val guidance = relevant.flatMap { method ->
                food.rulesFor(method).map { "${method.name}: ${it.opportunity} ${it.risk}" }
            }
            if (guidance.isNotEmpty()) put("handling", filter.optional(guidance))
            else if (relevant.any { it.item.kind == "CookingMethod" }) {
                put("behaviour", entry.cookingBehaviour)
                gaps += "No specific preparation rule for ${entry.name} with the selected method."
            }
        }
    }
    val advice = filter.principles(guidanceFor(decision, state.roles, chosen.any { Capability.PAN in it.required }))
    if (advice.isNotEmpty()) fields["guidance"] = advice
    if (chosen.isNotEmpty()) fields["techniques"] = chosen.map { method ->
        val technique = method.item.entry as Technique
        mapOf("method" to method.name, "needs" to method.needs(settings.kitchen),
            "procedure" to technique.procedure, "done" to technique.completionIndicators)
    }
}
