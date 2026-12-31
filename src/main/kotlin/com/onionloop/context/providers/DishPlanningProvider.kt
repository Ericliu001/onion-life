package com.onionloop.context.providers

import com.onionloop.context.*
import com.onionloop.knowledge.*
import com.onionloop.model.Technique

internal fun ContextRequest.planDish(out: ContextResponse) = with(out) {
    settings.profile["preferences"]?.let { fields["preferences"] = it }
    if (settings.limits.isNotEmpty()) fields["limits"] = settings.limits
    if (settings.targets.isNotEmpty()) fields["nutritionTargets"] = settings.targets
    if (settings.excluded.isNotEmpty()) fields["exclude"] = settings.excluded.map { it.ref }
    fields["equipment"] = settings.kitchen.available.map { it.ref }
    fields["estimatedPrepMinutesPerServing"] = state.foods.sumOf { it.prepMinutes }
    fields["contributions"] = state.foods.associate { it.item.ref to it.functions }
    if (state.foods.isEmpty()) selectIngredients(out)
    val methods = cookingOptions(out)
    val choices = filter.techniques(methods)
    val advice = filter.principles(guidanceFor(decision, state.roles, choices.any { Capability.PAN in it.required }))
    if (advice.isNotEmpty()) fields["guidance"] = advice
    fields["cookingOptions"] = choices.map { method ->
        precautions += "${method.name}: ${(method.item.entry as Technique).precautions}"
        mapOf("method" to method.name, "benefits" to method.benefits,
            "effort" to method.effort, "needs" to method.needs(settings.kitchen))
    }
    if (methods.isEmpty()) gaps += "No matching cooking method. Consider a dish without heating."
}
