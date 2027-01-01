package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.salmonRaw
import com.onionloop.model.*

internal val salmon = Ingredient(
    name = "Salmon",
    aliases = emptyList(),
    category = "Seafood",
    nutritionProfiles = listOf(salmonRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Oily fish fillet",
    flavour = "Rich",
    aroma = "Marine",
    texture = "Flaky",
    edibleParts = "Flesh and scaled skin",
    preparation = "Remove pin bones",
    cookingBehaviour = "Flakes as proteins set",
    typicalQuantity = "150 g per serving",
    selection = "Firm fillet",
    storage = "Keep chilled",
    precautions = "Check for bones",
    notes = "Even thickness helps",
)
