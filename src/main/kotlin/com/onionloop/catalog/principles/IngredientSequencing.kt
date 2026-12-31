package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val ingredientSequencing = CulinaryPrinciple(
    name = "Ingredient Sequencing", category = "Cooking technique",
    description = "Stagger additions",
    mechanism = "Ingredients soften at different rates",
    conditions = "Firm and tender pieces share a pan",
    effects = "More even doneness",
    practicalApplications = listOf("Use one pan. Start with firmer pieces and add tender leaves last."),
    commonMistakes = listOf("Adding everything together"),
    limitations = "Respect safe cooking requirements",
)
