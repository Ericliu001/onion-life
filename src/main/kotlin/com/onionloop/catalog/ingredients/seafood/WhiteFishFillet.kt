package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.whiteFishFilletRaw
import com.onionloop.model.*

internal val whiteFishFillet = Ingredient(
    name = "White Fish Fillet",
    aliases = emptyList(),
    category = "Seafood",
    nutritionProfiles = listOf(whiteFishFilletRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Mild lean fish cut",
    flavour = "Delicate",
    aroma = "Marine",
    texture = "Flaky",
    edibleParts = "Flesh",
    preparation = "Check for bones and pat dry",
    cookingBehaviour = "Thin edges cook first",
    typicalQuantity = "150 g per serving",
    selection = "Intact chilled pack",
    storage = "Refrigerate sealed below ready-to-eat food",
    precautions = "Keep raw seafood separate and cook thoroughly",
    notes = "Fold thin ends underneath",
)
