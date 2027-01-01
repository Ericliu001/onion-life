package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.mustardAsSold
import com.onionloop.model.*

internal val mustard = Ingredient(
    name = "Mustard",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(mustardAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground mustard seed condiment",
    flavour = "Sharp",
    aroma = "Pungent",
    texture = "Smooth",
    edibleParts = "Paste",
    preparation = "Whisk into dressings",
    cookingBehaviour = "Heat mellows pungency",
    typicalQuantity = "5 g per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Helps emulsify vinaigrettes",
)
