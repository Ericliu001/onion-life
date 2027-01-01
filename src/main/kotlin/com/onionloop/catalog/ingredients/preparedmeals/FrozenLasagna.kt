package com.onionloop.catalog.ingredients.preparedmeals

import com.onionloop.catalog.nutrition.preparedmeals.frozenLasagnaUnprepared
import com.onionloop.model.*

internal val frozenLasagna = Ingredient(
    name = "Frozen Lasagna",
    aliases = listOf("Frozen Lasagne"),
    category = "PreparedMeal",
    nutritionProfiles = listOf(frozenLasagnaUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Lasagna (frozen pack)",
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
