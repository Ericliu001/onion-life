package com.onionloop.context

import com.onionloop.context.CookingDecision.*
import com.onionloop.context.providers.*
import com.onionloop.model.FoodSafetyRule
import com.onionloop.model.Ingredient
import com.onionloop.model.Technique
import com.onionloop.recipe.Fields

internal object ContextEngine {
    fun context(options: Map<String, String>): Fields {
        val request = ContextRequest(options)
        val response = ContextResponse()
        with(request) {
            response.fields["decision"] = decision
            if (priorities.isNotEmpty()) response.fields["priorities"] = priorities
            state.plan?.let { response.fields["recipe"] = it.name }
            state.stepNumber?.let {
                response.fields["step"] = it
                response.fields["ingredients"] = state.foods.map { food -> food.item.ref }
            }
            constraints(response)
            when (decision) {
                PLAN_DISH -> planDish(response)
                SELECT_INGREDIENTS -> selectIngredients(response)
                SELECT_COOKING_METHOD -> selectCookingMethod(response)
                PLAN_PREPARATION -> planPreparation(response)
                BALANCE_FLAVOUR -> balanceFlavour(response)
                PLAN_EXECUTION -> planExecution(response)
                SIMPLIFY_RECIPE -> simplifyRecipe(response)
                REVIEW_RECIPE -> reviewRecipe(response)
            }
        }
        return response.result()
    }

    private fun ContextRequest.constraints(response: ContextResponse) = with(response) {
        for (item in state.allItems.intersect(settings.excluded.toSet())) issues += "Excluded ingredient ${item.ref}"
        for (food in state.foods) {
            val entry = food.item.entry as Ingredient
            precautions += "${entry.name}: ${entry.precautions}"
            settings.number("maxPrepMinutes")?.let {
                if (food.prepMinutes > it) issues += "${entry.name} exceeds $it min estimated prep per serving"
            }
        }
        for (method in state.techniques) {
            if (!settings.kitchen.supports(method) && settings.kitchen.constrained)
                issues += "${method.name} is unavailable in this kitchen"
            if (method.effort > settings.maxEffort) issues += "${method.name} exceeds ${settings.maxEffort} effort"
            if (method.item.kind == "CookingMethod" && settings.number("maxCookingVessels") == 0)
                issues += "${method.name} needs a cooking vessel"
            precautions += "${method.name}: ${(method.item.entry as Technique).precautions}"
        }
        val steps = state.step?.let { listOf(it) } ?: state.plan?.steps.orEmpty()
        for (rule in steps.flatMap { it.rules }.distinct()) {
            precautions += (rule.entry as FoodSafetyRule).requirements
        }
        val report = effort
        if (report != null) {
            issues += report.warnings
            for ((key, result) in report.constraints) {
                if (result == "unknown") gaps += "$key cannot be checked"
                else if (result.startsWith("exceeds")) issues += "$key $result"
            }
        } else {
            val prep = state.foods.sumOf { it.prepMinutes }
            settings.number("maxIngredients")?.let {
                if (state.allItems.size > it) issues += "Ingredient count exceeds $it"
            }
            for (key in listOf("maxActiveMinutes", "maxElapsedMinutes")) {
                settings.number(key)?.let {
                    if (prep > it) issues += "Estimated preparation alone exceeds $key ($it min)"
                }
            }
        }
    }
}
