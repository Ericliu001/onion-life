package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.catalog.nutrition.preparedfoods.frozenMeatballsUnprepared
import com.onionloop.model.*

internal val frozenMeatballs = Ingredient(
    name = "Frozen Meatballs",
    aliases = emptyList(),
    category = "PreparedFood",
    nutritionProfiles = listOf(frozenMeatballsUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Meatballs (frozen pack)",
    flavour = "Savoury",
    aroma = "Depends on seasoning",
    texture = "Creamy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Use the cooking method specified on the pack before adding to a sauce.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
