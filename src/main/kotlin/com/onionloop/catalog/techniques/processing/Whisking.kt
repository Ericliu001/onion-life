package com.onionloop.catalog.techniques.processing

import com.onionloop.model.Technique

internal val whisking = Technique(
    name = "Whisking",
    category = "Processing",
    description = "Beat rapidly",
    principle = "Shear disperses ingredients",
    purpose = "Blend or aerate",
    procedure = listOf("Tilt bowl", "Beat in quick strokes"),
    heatLevel = "None",
    temperature = "Recipe dependent",
    duration = "Until homogeneous",
    flavourEffect = "Distributes seasoning",
    textureEffect = "Can incorporate air",
    nutritionalEffect = "No added ingredients",
    expectedResult = "Uniform mixture",
    completionIndicators = "No visible streaks",
    commonMistakes = listOf("Overbeating"),
    precautions = "Use a stable bowl",
)
