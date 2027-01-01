package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.frozenPierogiUnprepared
import com.onionloop.model.*

internal val frozenPierogi = Ingredient(
    name = "Frozen Pierogi",
    aliases = emptyList(),
    category = "PreparedFood",
    nutritionProfiles = listOf(frozenPierogiUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Pierogi (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Check the filling and use the package method before adding sauce or broth.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
