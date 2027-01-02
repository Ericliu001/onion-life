package com.onionloop.catalog.techniques

internal data object Slicing : CookingTechnique(
    name = "Slicing",
    description = "Cut uniform pieces",
    principle = "Equal thickness reduces variation",
    purpose = "Even cooking",
    procedure = listOf("Stabilise food", "Slice across at regular intervals"),
    flavourEffect = "Exposes more surface",
    textureEffect = "Shortens fibres when cut across",
    expectedResult = "Even slices",
    completionIndicators = "Check thickness",
    commonMistakes = listOf("Uneven cuts"),
    precautions = "Protect fingertips",
)
