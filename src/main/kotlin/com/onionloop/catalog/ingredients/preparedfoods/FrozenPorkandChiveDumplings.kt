package com.onionloop.catalog.ingredients.preparedfoods

import com.onionloop.model.*

internal val frozenPorkandChiveDumplings = Ingredient(
    name = "Frozen Pork and Chive Dumplings",
    aliases = emptyList(),
    category = "PreparedFood",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Pork and Chive Dumplings (frozen pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Check the filling and use the package method before adding sauce or broth.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
