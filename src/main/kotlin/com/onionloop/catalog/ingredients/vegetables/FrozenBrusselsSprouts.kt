package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.frozenBrusselsSproutsUnprepared
import com.onionloop.model.*

internal val frozenBrusselsSprouts = Ingredient(
    name = "Frozen Brussels Sprouts",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(frozenBrusselsSproutsUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Brussels Sprouts (frozen pack)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Spread over a wide pan so steam can escape.",
    typicalQuantity = "80 g as a side",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
