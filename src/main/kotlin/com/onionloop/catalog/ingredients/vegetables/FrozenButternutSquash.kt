package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.frozenButternutSquashUnprepared
import com.onionloop.model.*

internal val frozenButternutSquash = Ingredient(
    name = "Frozen Butternut Squash",
    aliases = listOf("Frozen Butternut Pumpkin"),
    category = "Vegetable",
    nutritionProfiles = listOf(frozenButternutSquashUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Butternut Squash (frozen pack)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Firm",
    edibleParts = "Trimmed produce",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Use in a thick soup or roast in a single layer.",
    typicalQuantity = "80 g as a side",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
