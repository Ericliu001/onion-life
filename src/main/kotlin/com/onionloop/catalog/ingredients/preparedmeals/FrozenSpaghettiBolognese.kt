package com.onionloop.catalog.ingredients.preparedmeals

import com.onionloop.model.*

internal val frozenSpaghettiBolognese = Ingredient(
    name = "Frozen Spaghetti Bolognese",
    aliases = emptyList(),
    category = "PreparedMeal",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Spaghetti Bolognese (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Check the sauce and seasoning before adding garnishes.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
