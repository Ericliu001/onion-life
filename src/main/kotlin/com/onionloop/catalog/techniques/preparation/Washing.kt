package com.onionloop.catalog.techniques.preparation

import com.onionloop.model.Technique

internal val washing = Technique(
    name = "Washing",
    category = "Preparation",
    description = "Rinse produce",
    principle = "Running water loosens grit",
    purpose = "Remove dirt",
    procedure = listOf("Rinse under running water", "Rub gently", "Drain"),
    heatLevel = "None",
    temperature = "Cool",
    duration = "Until clean",
    flavourEffect = "Removes grit",
    textureEffect = "Preserves firmness",
    nutritionalEffect = "Minimal change",
    expectedResult = "Clean surface",
    completionIndicators = "No visible dirt",
    commonMistakes = listOf("Leaving soil in creases"),
    precautions = "Use potable water",
)
