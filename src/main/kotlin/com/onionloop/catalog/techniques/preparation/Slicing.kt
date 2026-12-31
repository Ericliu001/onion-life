package com.onionloop.catalog.techniques.preparation

import com.onionloop.model.Technique

internal val slicing = Technique(
    name = "Slicing",
    category = "Preparation",
    description = "Cut uniform pieces",
    principle = "Equal thickness reduces variation",
    purpose = "Even cooking",
    procedure = listOf("Stabilise food", "Slice across at regular intervals"),
    heatLevel = "None",
    temperature = "Ambient",
    duration = "Depends on quantity",
    flavourEffect = "Exposes more surface",
    textureEffect = "Shortens fibres when cut across",
    nutritionalEffect = "No heat applied",
    expectedResult = "Even slices",
    completionIndicators = "Check thickness",
    commonMistakes = listOf("Uneven cuts"),
    precautions = "Protect fingertips",
)
