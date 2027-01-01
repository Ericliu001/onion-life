package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val riceCooking = Technique(
    name = "Rice Cooking",
    category = "Cooking",
    description = "Cook rice in a measured amount of water until it is absorbed",
    principle = "Starch swells as the grains take up hot water",
    purpose = "Cook rice for one meal or several",
    procedure = listOf("Rinse and drain the rice", "Add measured water", "Bring to a boil, cover and cook on low, or run the rice cooker program", "Rest covered, then fluff"),
    heatLevel = "High to boil, then low",
    temperature = "Gentle steam under a closed lid",
    duration = "10–12 minutes for white rice and 25–35 minutes for brown, plus 10 minutes resting. Follow the pack",
    flavourEffect = "Mild",
    textureEffect = "Swollen, tender grains",
    nutritionalEffect = "Dry rice gains weight from water, so weigh cooked portions separately",
    expectedResult = "Separate tender grains",
    completionIndicators = "The water is absorbed and the grains are tender through",
    commonMistakes = listOf("Lifting the lid early", "Leaving cooked rice to cool in the pot"),
    precautions = "Serve at once or cool quickly. Follow the cooked rice and pasta safety rule",
)
