package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.frozenCookedShrimpCooked
import com.onionloop.model.*

internal val frozenCookedShrimp = Ingredient(
    name = "Frozen Cooked Shrimp",
    aliases = listOf("Frozen Cooked Prawns"),
    category = "Seafood",
    nutritionProfiles = listOf(frozenCookedShrimpCooked),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Cooked Shrimp (frozen pack)",
    flavour = "Savoury",
    aroma = "Marine",
    texture = "Tender",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Follow the package directions and avoid prolonged reheating.",
    typicalQuantity = "120 g as a main",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
