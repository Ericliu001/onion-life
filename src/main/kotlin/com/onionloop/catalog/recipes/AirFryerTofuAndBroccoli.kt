package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val airFryerTofuAndBroccoli = Recipe(
    name = "Crispy tofu with steamed broccoli and sesame soy",
    file = "recipes/air-fryer-tofu-and-broccoli/recipe.md",
    portions = 1,
    totalMinutes = 18,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Tofu", "Broccoli"),
    leftovers = Leftovers.EAT_FRESH,
    leftoverTip = "The tofu softens once stored. Cook only what will be eaten.",
)
