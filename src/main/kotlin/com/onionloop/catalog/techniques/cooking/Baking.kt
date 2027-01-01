package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val baking = Technique(
    name = "Baking",
    category = "Cooking",
    description = "Cook with dry heat in an oven",
    principle = "Hot air heats the surface and then the centre",
    purpose = "Cook traybakes and baked dishes with little attention",
    procedure = listOf("Preheat the oven", "Spread food evenly in a tray or dish", "Bake, turning if needed", "Check the centre"),
    heatLevel = "Moderate to hot",
    temperature = "180–220°C for most vegetables and baked dishes. Check whether the recipe means fan or conventional",
    duration = "20–60 minutes depending on size and depth",
    flavourEffect = "Browns exposed surfaces",
    textureEffect = "Crisps edges and softens centres",
    nutritionalEffect = "Added fat increases energy",
    expectedResult = "Browned surface with a cooked centre",
    completionIndicators = "The surface is golden and the centre is tender or hot throughout",
    commonMistakes = listOf("Crowding the tray", "Skipping preheating"),
    precautions = "Use oven-safe dishes and oven mitts",
)
