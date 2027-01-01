package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.shrimpRaw
import com.onionloop.model.*

internal val shrimp = Ingredient(
    name = "Shrimp",
    aliases = listOf("Prawn", "Prawns"),
    category = "Seafood",
    nutritionProfiles = listOf(shrimpRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Raw peeled crustaceans",
    flavour = "Sweet",
    aroma = "Marine",
    texture = "Springy",
    edibleParts = "Tail meat",
    preparation = "Remove remaining shell and vein",
    cookingBehaviour = "Firm up quickly",
    typicalQuantity = "120 g per serving",
    selection = "Intact chilled pack",
    storage = "Refrigerate sealed below ready-to-eat food",
    precautions = "Keep raw seafood separate and cook thoroughly",
    notes = "Choose similar sizes",
)
