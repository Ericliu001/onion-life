package com.onionloop.catalog.techniques.storage

import com.onionloop.model.Technique

internal val thawing = Technique(
    name = "Thawing",
    category = "Storage",
    description = "Defrost frozen food while it stays cold",
    principle = "Slow warming keeps the surface out of the danger zone",
    purpose = "Get frozen food ready to cook or reheat",
    procedure = listOf("Move to the fridge the day before", "Place on a plate to catch liquid", "Cook or reheat once thawed"),
    heatLevel = "None",
    temperature = "Below 5°C in the fridge",
    duration = "Overnight for single portions and longer for large pieces",
    flavourEffect = "Little change",
    textureEffect = "Liquid drains from watery foods",
    nutritionalEffect = "Some nutrients are lost in liquid that drains away",
    expectedResult = "Cold, fully thawed food",
    completionIndicators = "No ice remains in the centre",
    commonMistakes = listOf("Thawing on the bench", "Thawing more than will be eaten"),
    precautions = "Use thawed leftovers within 24 hours. Cook food at once if it was thawed in a microwave",
)
