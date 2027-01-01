package com.onionloop.catalog.ingredients.spices

import com.onionloop.model.*

internal val groundCumin = Ingredient(
    name = "Ground Cumin",
    aliases = emptyList(),
    category = "Spice",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Powdered cumin seed",
    flavour = "Warm and earthy",
    aroma = "Pungent",
    texture = "Fine powder",
    edibleParts = "Ground seed",
    preparation = "Measure before adding",
    cookingBehaviour = "Fragrance intensifies briefly in warm oil",
    typicalQuantity = "Half a teaspoon per serving",
    selection = "Strong aroma",
    storage = "Seal away from light",
    precautions = "Scorches easily",
    notes = "Use low heat",
)
