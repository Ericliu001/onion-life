package com.onionloop.catalog.techniques.storage

import com.onionloop.model.Technique

internal val freezing = Technique(
    name = "Freezing",
    category = "Storage",
    description = "Freeze raw or cooked food in usable portions",
    principle = "Cold stops microbial growth but does not reliably kill bacteria",
    purpose = "Keep food beyond its fridge limit",
    procedure = listOf("Pack in meal-size portions", "Press out air and leave room for liquids to expand", "Label with the contents and date", "Freeze flat in a single layer"),
    heatLevel = "None",
    temperature = "-18°C or colder",
    duration = "Use cooked leftovers within 3 months",
    flavourEffect = "Seasoning can fade or change, so taste after reheating",
    textureEffect = "Ice crystals soften watery foods",
    nutritionalEffect = "Little change for most foods",
    expectedResult = "Solid, separate portions",
    completionIndicators = "Portions are frozen solid",
    commonMistakes = listOf("Freezing one large block", "Freezing food that has reached its fridge limit"),
    precautions = "Never refreeze thawed raw food without cooking it first",
)
