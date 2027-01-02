package com.onionloop.catalog.techniques

internal data object Plating : CookingTechnique(
    name = "Plating",
    description = "Arrange food for serving",
    principle = "Portion and distribute components",
    purpose = "Present equal servings",
    procedure = listOf("Divide portions", "Arrange neatly"),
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
