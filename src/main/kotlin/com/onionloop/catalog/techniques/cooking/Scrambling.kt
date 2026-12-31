package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val scrambling = Technique(
    name = "Scrambling", category = "Cooking",
    description = "Fold beaten eggs in a warm pan",
    principle = "Gentle heat sets egg proteins into curds",
    purpose = "Form tender curds",
    procedure = listOf("Beat eggs", "Warm a lightly oiled pan", "Fold set edges toward the centre until fully set"),
    heatLevel = "Medium-low", temperature = "Avoid browning", duration = "About 2–4 minutes",
    flavourEffect = "Mild egg flavour", textureEffect = "Soft curds",
    nutritionalEffect = "Added fat increases energy", expectedResult = "Evenly set eggs",
    completionIndicators = "Firm curds with no liquid egg",
    commonMistakes = listOf("Excessive heat", "Leaving eggs stationary"),
    precautions = "Clean hands and utensils after handling raw egg",
)
