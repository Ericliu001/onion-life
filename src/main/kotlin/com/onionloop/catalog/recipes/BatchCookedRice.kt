package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val batchCookedRice = Recipe(
    name = "Batch-cooked white rice",
    file = "recipes/batch-cooked-rice/recipe.md",
    portions = 4,
    totalMinutes = 32,
    planningRole = PlanningRole.BASE,
    perishables = emptyList(),
    leftovers = Leftovers.FREEZES,
    leftoverTip = "Freeze portions that will not be eaten within 2 days. Reheat once, with a spoonful of water.",
)
