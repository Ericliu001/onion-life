package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.frozenOnionRingsUnprepared
import com.onionloop.model.*

internal val frozenOnionRings = Ingredient(
    name = "Frozen Onion Rings",
    aliases = emptyList(),
    category = "PreparedFood",
    nutritionProfiles = listOf(frozenOnionRingsUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.BREADED, ProcessingType.PREPARED),
    cookingState = CookingState.PARTIALLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Onion Rings (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Crisp coating when cooked",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Serve dips separately to keep the coating crisp.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
