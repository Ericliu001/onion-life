package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val flavourBalance = CulinaryPrinciple(
    name = "Flavour Balance", category = "Cooking technique",
    description = "Adjust contrasting tastes",
    mechanism = "Sourness can offset perceived richness",
    conditions = "A finished dish tastes heavy",
    effects = "Lighter perceived finish",
    practicalApplications = listOf("Taste the finished, ready-to-eat dish before adjusting richness with acidity."),
    commonMistakes = listOf("Adding acid without tasting"),
    limitations = "Acid may split dairy sauces",
)
