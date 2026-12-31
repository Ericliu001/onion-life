package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val stirFrying = Technique(
    name = "Stir Frying", category = "Cooking",
    description = "Toss small pieces rapidly in a hot pan",
    principle = "Frequent movement distributes heat",
    purpose = "Cook quickly while retaining texture",
    procedure = listOf("Prepare ingredients first", "Heat oil", "Toss small batches", "Add sauce near the end"),
    heatLevel = "Medium-high", temperature = "Below the oil smoke point", duration = "A few minutes per batch",
    flavourEffect = "Browns surfaces", textureEffect = "Crisp-tender vegetables",
    nutritionalEffect = "Added fat increases energy", expectedResult = "Evenly cooked pieces",
    completionIndicators = "Vegetables are bright and tender with slight resistance",
    commonMistakes = listOf("Crowding the pan", "Adding sauce too soon"),
    precautions = "Drain vegetables to minimise splatter",
)
