package com.onionloop.catalog.recipes

import com.onionloop.model.Leftovers
import com.onionloop.model.PlanningRole
import com.onionloop.model.Recipe

internal val gingerSesameTofuWithBokChoy = Recipe(
    name = "Ginger and sesame tofu with bok choy",
    file = "recipes/ginger-sesame-tofu-with-bok-choy/recipe.md",
    portions = 2,
    totalMinutes = 22,
    planningRole = PlanningRole.COMPLETE_MEAL,
    perishables = listOf("Tofu", "Bok Choy", "Ginger", "Garlic"),
    leftovers = Leftovers.FRIDGE,
    leftoverTip = "The bok choy loses its crunch. Store rice separately.",
)
