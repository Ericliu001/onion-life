package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val cuminCarrots = Recipe(
    name = "Cumin pan-roasted carrots",
    file = "recipes/cumin-carrots/recipe.md",
    portions = 2,
    totalMinutes = 20,
    planningRole = PlanningRole.SIDE,
    perishables = listOf("Carrot"),
    leftovers = Leftovers.FRIDGE,
    leftoverTip = "Reheat in a hot pan. The edges soften in the fridge.",
)
