package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val blackBeanCornChilli = Recipe(
    name = "Black bean and corn chilli",
    file = "recipes/black-bean-corn-chilli/recipe.md",
    portions = 4,
    totalMinutes = 49,
    planningRole = PlanningRole.PANTRY_MEAL,
    perishables = listOf("Canned Black Beans", "Canned Tomatoes", "Onion", "Carrot", "Garlic"),
    leftovers = Leftovers.FREEZES,
    leftoverTip = "Reheat with a splash of water. Serve with rice, in a tortilla or over a baked potato.",
)
