package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val microwaveSteaming = Technique(
    name = "Microwave Steaming",
    category = "Cooking",
    description = "Soften vegetables with steam in a vented microwave-safe bowl",
    principle = "Water in the bowl and food produces steam",
    purpose = "Tenderise without surface browning",
    procedure = listOf("Cut evenly", "Add a splash of water", "Cover with a vented microwave-safe lid",
        "Heat in intervals and redistribute", "Allow to stand"),
    heatLevel = "High power in short intervals",
    temperature = "Power depends on wattage",
    duration = "Depends on portion, cut and wattage",
    flavourEffect = "Mild, without roasted notes",
    textureEffect = "Moist and tender",
    nutritionalEffect = "Some soluble nutrients may enter the liquid",
    expectedResult = "Evenly tender vegetables",
    completionIndicators = "A thick piece yields with slight resistance",
    commonMistakes = listOf("Uneven pieces", "Sealing the lid"),
    precautions = "Use a vented microwave-safe cover and open away from the face.",
)
