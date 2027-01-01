package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.frozenGreenBeansUnprepared
import com.onionloop.model.*

internal val frozenGreenBeans = Ingredient(
    name = "Frozen Green Beans",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(frozenGreenBeansUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Green Beans (frozen pack)",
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
