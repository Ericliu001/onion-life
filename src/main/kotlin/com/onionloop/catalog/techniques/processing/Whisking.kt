package com.onionloop.catalog.techniques

internal data object Whisking : CookingTechnique(
    name = "Whisking",
    description = "Beat rapidly",
    principle = "Shear disperses ingredients",
    purpose = "Blend or aerate",
    procedure = listOf("Tilt bowl", "Beat in quick strokes"),
    duration = "Until homogeneous",
    flavourEffect = "Distributes seasoning",
    textureEffect = "Can incorporate air",
    expectedResult = "Uniform mixture",
    completionIndicators = "No visible streaks",
    commonMistakes = listOf("Overbeating"),
    precautions = "Use a stable bowl",
)
