package com.onionloop.catalog.techniques.processing

import com.onionloop.model.Technique

internal val mixing = Technique(
    name = "Mixing", category = "Processing", description = "Combine components in a bowl",
    principle = "Distribute seasoning evenly", purpose = "Coat without crushing",
    procedure = listOf("Stir dressing first", "Fold in the remaining ingredients"),
    heatLevel = "None", temperature = "As required by ingredients", duration = "About one minute",
    flavourEffect = "Even seasoning", textureEffect = "Coats pieces", nutritionalEffect = "Depends on ingredients",
    expectedResult = "Evenly combined", completionIndicators = "No pockets of unmixed dressing",
    commonMistakes = listOf("Overmixing soft ingredients"), precautions = "Use a clean bowl and utensil",
)
