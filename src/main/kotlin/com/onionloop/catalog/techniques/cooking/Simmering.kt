package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val simmering = Technique(
    name = "Simmering",
    category = "Cooking",
    description = "Cook gently in liquid just below a boil",
    principle = "Steady moist heat softens food while flavours mix",
    purpose = "Cook soups, stews, curries and sauces",
    procedure = listOf("Bring the liquid to a boil", "Lower the heat until small bubbles rise", "Stir now and then, scraping the base", "Cook until tender and thickened"),
    heatLevel = "Low to medium-low",
    temperature = "Just below boiling",
    duration = "15–40 minutes for most vegetables and lentils",
    flavourEffect = "Blends and deepens flavours",
    textureEffect = "Softens food and thickens the liquid",
    nutritionalEffect = "Some nutrients move into the liquid, which is eaten with the dish",
    expectedResult = "Tender food in a flavoured liquid",
    completionIndicators = "Small bubbles rise steadily and the densest piece is tender",
    commonMistakes = listOf("Boiling hard so the base catches", "Leaving thick mixtures unstirred"),
    precautions = "Stand back from steam and stir thick mixtures carefully as they can spit",
)
