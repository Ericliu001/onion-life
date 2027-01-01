package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val tomatoEggRice = Recipe(
    name = "Chinese tomato and egg rice",
    file = "recipes/tomato-egg-rice/recipe.md",
    portions = 1,
    totalMinutes = 13,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Tomato", "Chicken Egg"),
    leftovers = Leftovers.FRIDGE,
    leftoverTip = "Store the tomato and egg without the rice. Reheat until steaming hot. The eggs become firmer.",
)
