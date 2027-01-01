package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val tunaMayoCucumberRice = Recipe(
    name = "Japanese-style tuna mayo rice bowl with quick-pickled cucumber",
    file = "recipes/tuna-mayo-cucumber-rice/recipe.md",
    portions = 1,
    totalMinutes = 5,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Cucumber", "Canned Tuna"),
    leftovers = Leftovers.EAT_FRESH,
    leftoverTip = "The cucumber turns watery and the rice cannot be reheated once mixed with the cool toppings.",
)
