package com.onionloop.catalog.techniques.finishing

import com.onionloop.model.Technique

internal val plating = Technique(
    name = "Plating",
    category = "Finishing",
    description = "Arrange food for serving",
    principle = "Portion and distribute components",
    purpose = "Present equal servings",
    procedure = listOf("Divide portions", "Arrange neatly"),
    heatLevel = "None",
    temperature = "Serving temperature",
    duration = "Just before serving",
    flavourEffect = "Distributes seasoning",
    textureEffect = "Keeps crisp items apart from liquid",
    nutritionalEffect = "Determines portion size",
    expectedResult = "Ready portions",
    completionIndicators = "Even portions",
    commonMistakes = listOf("Overcrowding"),
    precautions = "Use clean dishes",
)
