package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val paprikaChickpeasWithGarlicSpinach = Recipe(
    name = "Paprika chickpeas with garlic spinach and Greek yoghurt",
    file = "recipes/paprika-chickpeas-with-garlic-spinach/recipe.md",
    portions = 2,
    totalMinutes = 20,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Spinach", "Greek Yogurt", "Canned Chickpeas", "Garlic"),
    leftovers = Leftovers.FRIDGE,
    leftoverTip = "Keep the yoghurt separate. The chickpeas lose their crunch.",
)
