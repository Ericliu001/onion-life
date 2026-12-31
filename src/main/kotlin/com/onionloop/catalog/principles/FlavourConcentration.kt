package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val flavourConcentration = CulinaryPrinciple(
    name = "Flavour Concentration", category = "Cooking technique",
    description = "Concentrate a sauce",
    mechanism = "Evaporation removes water",
    conditions = "Sauce is too dilute",
    effects = "Stronger flavour and thicker texture",
    practicalApplications = listOf("Reduce a thin sauce uncovered before adding delicate ingredients."),
    commonMistakes = listOf("Salting before reduction"),
    limitations = "Salt also concentrates",
)
