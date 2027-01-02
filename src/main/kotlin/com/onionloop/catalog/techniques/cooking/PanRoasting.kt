package com.onionloop.catalog.techniques

internal data object PanRoasting : CookingTechnique(
    name = "Pan Roasting",
    description = "Brown food in a shallow pan",
    principle = "Contact conducts heat",
    purpose = "Brown surfaces while softening centres",
    procedure = listOf("Warm pan", "Arrange in one layer", "Turn periodically"),
    heatLevel = "Medium",
    temperature = "Adjust to maintain gentle sizzling",
    flavourEffect = "Develops roasted notes",
    textureEffect = "Tender centre and browned edges",
    nutritionalEffect = "Moisture loss changes weight",
    expectedResult = "Browned exterior",
    completionIndicators = "Check surface colour and centre texture",
    commonMistakes = listOf("Overcrowding", "Excess heat"),
    precautions = "Watch for splatter",
)
