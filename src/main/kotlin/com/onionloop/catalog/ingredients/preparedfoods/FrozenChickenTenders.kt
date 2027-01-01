package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.model.*

internal val frozenChickenTenders = Ingredient(
    name = "Frozen Chicken Tenders",
    aliases = listOf("Frozen Chicken Strips"),
    category = "PreparedFood",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.BREADED, ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Chicken Tenders (frozen pack)",
    flavour = "Savoury",
    aroma = "Depends on seasoning",
    texture = "Crisp coating when cooked",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Space pieces apart and check the package for cooking instructions.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
