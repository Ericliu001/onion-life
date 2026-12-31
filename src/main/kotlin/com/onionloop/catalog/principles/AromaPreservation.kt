package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val aromaPreservation = CulinaryPrinciple(
    name = "Aroma Preservation", category = "Cooking technique",
    description = "Protect delicate aromas",
    mechanism = "Volatile compounds escape during heating",
    conditions = "Fresh herbs or aromatic oils are used",
    effects = "Brighter aroma",
    practicalApplications = listOf("Add delicate herbs off the heat to retain their fragrance."),
    commonMistakes = listOf("Prolonged heating"),
    limitations = "Some aromatics benefit from cooking",
)
