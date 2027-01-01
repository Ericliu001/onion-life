package com.onionloop.catalog.techniques.cooking

import com.onionloop.model.Technique

internal val boiling = Technique(
    name = "Boiling",
    category = "Cooking",
    description = "Cook in plenty of rapidly bubbling water",
    principle = "Moving water transfers heat quickly and evenly",
    purpose = "Cook pasta, potatoes and firm vegetables",
    procedure = listOf("Bring plenty of water to a rolling boil", "Add the food and stir", "Return to the boil and cook until tender", "Drain"),
    heatLevel = "High",
    temperature = "About 100°C at sea level",
    duration = "Follow the pack for pasta. 10–20 minutes for potato pieces",
    flavourEffect = "Mild, with seasoning from salted water",
    textureEffect = "Softens throughout",
    nutritionalEffect = "Some water-soluble nutrients are lost when the water is drained",
    expectedResult = "Evenly tender food",
    completionIndicators = "Pasta is tender to the bite, or a knife slides into vegetables",
    commonMistakes = listOf("Using too little water", "Overcooking food that will be reheated"),
    precautions = "Drain away from your face and keep pot handles turned in",
)
