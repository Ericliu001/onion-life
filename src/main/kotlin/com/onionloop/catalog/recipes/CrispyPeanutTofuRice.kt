package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val crispyPeanutTofuRice = Recipe(
    name = "Crispy peanut tofu rice bowl with cucumber",
    file = "recipes/crispy-peanut-tofu-rice/recipe.md",
    portions = 1,
    totalMinutes = 18,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Tofu", "Cucumber"),
    leftovers = Leftovers.EAT_FRESH,
    leftoverTip = "The tofu softens in the sauce. Make the peanut sauce ahead and cook the tofu fresh.",
)
