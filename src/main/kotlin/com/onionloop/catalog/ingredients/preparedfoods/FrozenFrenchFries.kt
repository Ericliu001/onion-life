package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.frozenFrenchFriesUnprepared
import com.onionloop.model.*

internal val frozenFrenchFries = Ingredient(
    name = "Frozen French Fries",
    aliases = listOf("Frozen Chips", "Frozen Oven Chips"),
    category = "PreparedFood",
    nutritionProfiles = listOf(frozenFrenchFriesUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.PARTIALLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen French Fries (frozen pack)",
    flavour = "Mild",
    aroma = "Roasted potato after cooking",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Leave gaps between pieces for a crisp finish.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
