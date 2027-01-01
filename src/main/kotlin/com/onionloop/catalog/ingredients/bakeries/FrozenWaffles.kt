package com.onionloop.catalog.ingredients.bakeries

import com.onionloop.catalog.nutrition.bakeries.frozenWafflesUnprepared
import com.onionloop.model.*

internal val frozenWaffles = Ingredient(
    name = "Frozen Waffles",
    aliases = emptyList(),
    category = "Bakery",
    nutritionProfiles = listOf(frozenWafflesUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Waffles (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Heat according to the pack just before serving.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
