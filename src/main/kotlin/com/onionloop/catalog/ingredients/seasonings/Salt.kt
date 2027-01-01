package com.onionloop.catalog.ingredients.seasonings

import com.onionloop.catalog.nutrition.seasonings.saltAsSold
import com.onionloop.model.*

internal val salt = Ingredient(
    name = "Salt",
    aliases = emptyList(),
    category = "Seasoning",
    nutritionProfiles = listOf(saltAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fine table salt",
    flavour = "Salty",
    aroma = "Odourless",
    texture = "Crystalline",
    edibleParts = "Crystals",
    preparation = "Measure sparingly",
    cookingBehaviour = "Dissolves in moisture",
    typicalQuantity = "A pinch to start",
    selection = "Fine grain for even distribution",
    storage = "Keep dry",
    precautions = "Account for sodium in sauces",
    notes = "Taste before adding more",
)
