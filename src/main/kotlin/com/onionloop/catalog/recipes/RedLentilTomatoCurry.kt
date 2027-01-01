package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val redLentilTomatoCurry = Recipe(
    name = "Red lentil and tomato curry",
    file = "recipes/red-lentil-tomato-curry/recipe.md",
    portions = 4,
    totalMinutes = 47,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Spinach", "Coconut Milk", "Canned Tomatoes", "Onion", "Ginger", "Garlic"),
    leftovers = Leftovers.FREEZES,
    leftoverTip = "Thickens when cold. Loosen with water and taste for salt when reheating.",
)
