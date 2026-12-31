package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val seasoningDistribution = CulinaryPrinciple(
    name = "Seasoning Distribution", category = "Cooking technique",
    description = "Spread seasoning evenly",
    mechanism = "Mixing disperses concentrated flavours",
    conditions = "A dressing or sauce coats several components",
    effects = "Consistent flavour",
    practicalApplications = listOf("Mix seasoning in the serving bowl before folding in the other ingredients."),
    commonMistakes = listOf("Seasoning only the top"),
    limitations = "Some dishes use deliberate contrasts",
)
