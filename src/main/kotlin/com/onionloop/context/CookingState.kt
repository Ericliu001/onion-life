package com.onionloop.context

import com.onionloop.knowledge.*
import com.onionloop.recipe.*

internal data class CookingState(
    val foods: List<IngredientKnowledge>,
    val techniques: List<MethodKnowledge>,
    val plan: Plan?,
    val stepNumber: Int?,
) {
    val step = stepNumber?.let { plan!!.steps[it - 1] }
    val roles = foods.flatMap { it.functions }.toSet()
    val allItems = plan?.shoppingList()?.keys ?: foods.map { it.item }.toSet()

    // Keep method advice scoped to the ingredients that actually reach that operation.
    fun foodsFor(method: MethodKnowledge): List<IngredientKnowledge> {
        if (plan == null || step != null) return foods
        val uses = plan.steps.indices.filter { method.item in plan.steps[it].methods }
        if (uses.isEmpty()) return foods
        val inputs = uses.flatMap { plan.ingredientsAt(it + 1) }.toSet()
        return foods.filter { it.item in inputs }
    }

    companion object {
        fun from(settings: Settings, plan: Plan?, number: Int?): CookingState {
            require(number == null || plan != null && number in 1..plan.steps.size) {
                "-Pstep requires a recipe file and a valid one-based step number"
            }
            val step = number?.let { plan!!.steps[it - 1] }
            val selected = when {
                plan == null -> settings.items("ingredients")
                number != null -> plan.ingredientsAt(number)
                else -> plan.shoppingList().keys
            }
            val chosen = settings.items("methods").ifEmpty {
                step?.methods ?: plan?.steps?.flatMap { it.methods }?.distinct().orEmpty()
            }
            return CookingState(selected.map { item -> ingredients.single { it.item == item } },
                chosen.map { item -> methods.single { it.item == item } }, plan, number)
        }
    }
}
