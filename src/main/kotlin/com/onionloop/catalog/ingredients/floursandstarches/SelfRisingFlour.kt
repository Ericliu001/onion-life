package com.onionloop.catalog.ingredients.floursandstarches

import com.onionloop.catalog.nutrition.floursandstarches.selfRisingFlourDry
import com.onionloop.model.*

internal val selfRisingFlour = Ingredient(
    name = "Self Rising Flour",
    aliases = listOf("Self Raising Flour", "Self-Raising Flour"),
    category = "FlourAndStarch",
    nutritionProfiles = listOf(selfRisingFlourDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Wheat flour with raising agents",
    flavour = "Mild",
    aroma = "Wheaty",
    texture = "Powdery",
    edibleParts = "Flour",
    preparation = "Sift before mixing",
    cookingBehaviour = "Aerates batter during baking",
    typicalQuantity = "50 g per serving",
    selection = "Dry intact pack",
    storage = "Keep sealed in a dry pantry",
    precautions = "Cook flour before eating",
    notes = "Account for included raising agents",
)
