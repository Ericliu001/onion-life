package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val microwaveReheating = Technique(
    name = "Microwave Reheating",
    category = "Cooking",
    description = "Heat already cooked food in a microwave-safe bowl",
    principle = "Redistributing food and standing time help reduce cold spots",
    purpose = "Warm a cooked component",
    procedure = listOf("Spread evenly in the bowl", "Heat in intervals", "Stir and allow to stand"),
    heatLevel = "Use package power guidance",
    temperature = "Power depends on wattage",
    duration = "Follow package directions for the portion and wattage",
    flavourEffect = "Little browning",
    textureEffect = "Steam can soften crisp surfaces",
    nutritionalEffect = "Moisture loss varies",
    expectedResult = "Evenly hot food",
    completionIndicators = "Hot throughout after stirring and standing, with no cold spots",
    commonMistakes = listOf("Leaving the centre cold", "Heating a sealed container"),
    precautions = "Use microwave-safe materials, vent covers and take care with steam.",
)
