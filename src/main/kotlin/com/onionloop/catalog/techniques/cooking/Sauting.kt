package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val sauting = Technique(
    name = "Sautéing",
    category = "Cooking",
    description = "Cook in a little fat while moving food",
    principle = "Thin fat film distributes heat",
    purpose = "Quick even heating",
    procedure = listOf("Warm fat", "Add food", "Toss frequently"),
    heatLevel = "Adjust to avoid scorching",
    temperature = "Depends on ingredient",
    duration = "Brief, until fragrant or tender",
    flavourEffect = "Releases aromas",
    textureEffect = "Can retain bite",
    nutritionalEffect = "Added fat increases energy",
    expectedResult = "Evenly coated food",
    completionIndicators = "Aroma develops without blackening",
    commonMistakes = listOf("Leaving food stationary"),
    precautions = "Keep handle stable",
)
