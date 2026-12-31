package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val airFrying = Technique(
    name = "Air Frying",
    category = "Cooking",
    description = "Brown food in a basket with circulating hot air",
    principle = "Airflow removes surface moisture and promotes browning",
    purpose = "Crisp the outside while cooking the centre",
    procedure = listOf("Dry the surface", "Space pieces in the basket", "Shake or turn partway through"),
    heatLevel = "Dry convection heat",
    temperature = "Follow the recipe and appliance instructions",
    duration = "Varies by thickness and basket load",
    flavourEffect = "Toasted notes",
    textureEffect = "Crisp edges",
    nutritionalEffect = "Water loss changes weight",
    expectedResult = "Evenly browned pieces",
    completionIndicators = "Edges are golden and the centre meets the food's doneness requirements",
    commonMistakes = listOf("Crowding the basket", "Adding wet sauce too early"),
    precautions = "Keep vents clear and avoid loose liners. Colour alone cannot establish doneness.",
)
