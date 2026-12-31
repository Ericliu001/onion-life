package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.knowledge.*
import com.onionloop.model.Ingredient
import com.onionloop.model.Technique

internal fun MethodKnowledge.needs(kitchen: Kitchen) = missing(kitchen.available).map { need ->
    capabilities.getValue(need).joinToString(" or ") { it.entry.name }
}

internal fun ContextRequest.cookingOptions(out: ContextResponse): List<MethodKnowledge> {
    val chosen = state.techniques.filter { it.item.kind == "CookingMethod" }
    val explicit = settings.names("methods").isNotEmpty()
    val options = eligible.filter { method ->
        method.item.kind == "CookingMethod" && (chosen.isEmpty() || method in chosen) &&
            (Transformation.REHEATING !in method.transformations || method in chosen)
    }
    if (explicit && chosen.isEmpty()) {
        out.issues += "Specify a cooking method for $decision"
        return emptyList()
    }
    if (explicit) for (method in chosen - options.toSet()) {
        out.issues += "${method.name} does not match the requested ingredients, resources or filters"
    }
    return options
}

internal fun ContextRequest.selectCookingMethod(out: ContextResponse) = with(out) {
    val options = cookingOptions(out)
    if (options.isEmpty()) gaps += "No matching cooking method for the specified constraints."
    if (ContextPriority.SPEED in priorities && options.any { it.item.kind == "CookingMethod" }) {
        gaps += "Method durations depend on portion and equipment. Compare elapsed time with a scheduled plan."
    }
    val selected = filter.techniques(options.sortedByDescending { method ->
        state.foodsFor(method).count { it.rulesFor(method).isNotEmpty() }
    })
    fields["methods"] = selected.map { method ->
        val technique = method.item.entry as Technique
        precautions += "${method.name}: ${technique.precautions}"
        buildMap {
            put("method", method.name)
            put("transformations", method.transformations)
            put("effort", method.effort)
            put("benefits", method.benefits)
            put("heat", technique.heatLevel)
            if (ContextPriority.SPEED in priorities) put("duration", technique.duration)
            put("needs", method.needs(settings.kitchen))
            put("done", technique.completionIndicators)
            val handling = state.foodsFor(method).mapNotNull { food ->
                val rules = food.rulesFor(method)
                if (rules.isEmpty()) null else food.item.entry.name to rules.map {
                    "${it.outcome}. ${it.opportunity} ${it.risk}"
                }
            }.toMap()
            if (handling.isNotEmpty()) put("handling", handling)
        }
    }
    for (food in state.foods) {
        val applicable = options.filter { food in state.foodsFor(it) }
        if (applicable.isNotEmpty() && applicable.none { food.rulesFor(it).isNotEmpty() }) {
            val entry = food.item.entry as Ingredient
            gaps += "${entry.name} has no matching transformation rule. Catalog behaviour: ${entry.cookingBehaviour}"
        }
    }
    if (selected.any { Capability.CONVECTION in it.required } && selected.any { Capability.MICROWAVE in it.required }) {
        fields["parallelOption"] = "Independent components can use the microwave and air fryer concurrently."
    }
}
