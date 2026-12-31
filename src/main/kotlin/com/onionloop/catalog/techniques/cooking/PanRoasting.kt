package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val panRoasting = Technique(
    name = "Pan Roasting",
    category = "Cooking",
    description = "Brown food in a shallow pan",
    principle = "Contact conducts heat",
    purpose = "Brown surfaces while softening centres",
    procedure = listOf("Warm pan", "Arrange in one layer", "Turn periodically"),
    heatLevel = "Medium",
    temperature = "Adjust to maintain gentle sizzling",
    duration = "Depends on thickness",
    flavourEffect = "Develops roasted notes",
    textureEffect = "Tender centre and browned edges",
    nutritionalEffect = "Moisture loss changes weight",
    expectedResult = "Browned exterior",
    completionIndicators = "Check surface colour and centre texture",
    commonMistakes = listOf("Overcrowding", "Excess heat"),
    precautions = "Watch for splatter",
)
