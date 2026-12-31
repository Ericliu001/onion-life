package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val heatManagement = CulinaryPrinciple(
    name = "Heat Management", category = "Cooking technique",
    description = "Moderate heat",
    mechanism = "Excessive heat can tighten proteins",
    conditions = "Delicate proteins are cooking",
    effects = "Tender texture",
    practicalApplications = listOf("Lower heat for delicate proteins and check doneness separately."),
    commonMistakes = listOf("Using maximum heat throughout"),
    limitations = "Texture alone cannot establish safety",
)
