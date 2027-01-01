package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.frozenPotatoPuffsUnprepared
import com.onionloop.model.*

internal val frozenPotatoPuffs = Ingredient(
    name = "Frozen Potato Puffs",
    aliases = listOf("Potato Gems", "Tater Tots"),
    category = "PreparedFood",
    nutritionProfiles = listOf(frozenPotatoPuffsUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Potato Puffs (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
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
