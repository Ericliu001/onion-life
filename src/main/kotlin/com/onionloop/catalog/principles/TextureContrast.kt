package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val textureContrast = CulinaryPrinciple(
    name = "Texture Contrast", category = "Cooking technique",
    description = "Contrast firm and soft textures",
    mechanism = "Moisture migrates into crisp surfaces",
    conditions = "Soft and crisp components share a dish",
    effects = "More distinct textures",
    practicalApplications = listOf("Keep a crisp element separate until serving to contrast with softer components."),
    commonMistakes = listOf("Dressing too early"),
    limitations = "Uniform textures may be intentional",
)
