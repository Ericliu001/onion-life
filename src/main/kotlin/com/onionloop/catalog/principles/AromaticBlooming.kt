package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val aromaticBlooming = CulinaryPrinciple(
    name = "Aromatic Blooming", category = "Cooking technique",
    description = "Extract spice aromas",
    mechanism = "Oil carries fat-soluble aroma compounds",
    conditions = "Ground spices and cooking fat are present",
    effects = "More aromatic oil",
    practicalApplications = listOf("Warm spices briefly in oil already used for the dish until fragrant."),
    commonMistakes = listOf("Scorching spices"),
    limitations = "Heat tolerance varies",
)
