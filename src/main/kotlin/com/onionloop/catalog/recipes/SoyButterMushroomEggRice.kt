package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val soyButterMushroomEggRice = Recipe(
    name = "Soy-butter mushroom and egg rice bowl",
    file = "recipes/soy-butter-mushroom-egg-rice/recipe.md",
    portions = 1,
    totalMinutes = 13,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Button Mushroom", "Chicken Egg", "Spring Onion", "Butter"),
    leftovers = Leftovers.EAT_FRESH,
    leftoverTip = "The eggs toughen when reheated. Rice cooked ahead works if it is within its storage limit.",
)
