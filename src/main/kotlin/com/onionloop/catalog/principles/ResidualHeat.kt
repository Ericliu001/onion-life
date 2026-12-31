package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val residualHeat = CulinaryPrinciple(
    name = "Residual Heat", category = "Cooking technique",
    description = "Account for carryover cooking",
    mechanism = "Stored heat continues softening vegetables",
    conditions = "Vegetables are nearly tender",
    effects = "Preserved bite",
    practicalApplications = listOf("Take tender vegetables off the heat while they still have bite."),
    commonMistakes = listOf("Holding vegetables in a hot pan"),
    limitations = "Carryover varies with mass",
)
