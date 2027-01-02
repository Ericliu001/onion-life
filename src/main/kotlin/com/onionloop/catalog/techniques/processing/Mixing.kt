package com.onionloop.catalog.techniques

internal data object Mixing : CookingTechnique(
    name = "Mixing", description = "Combine components in a bowl",
    principle = "Distribute seasoning evenly", purpose = "Coat without crushing",
    procedure = listOf("Stir dressing first", "Fold in the remaining ingredients"),
    duration = "About one minute",
    flavourEffect = "Even seasoning", textureEffect = "Coats pieces",
    expectedResult = "Evenly combined", completionIndicators = "No pockets of unmixed dressing",
    commonMistakes = listOf("Overmixing soft ingredients"), precautions = "Use a clean bowl and utensil",
)
