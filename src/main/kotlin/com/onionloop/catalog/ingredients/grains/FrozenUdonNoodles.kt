package com.onionloop.catalog.ingredients.grains

import com.onionloop.model.*

internal val frozenUdonNoodles = Ingredient(
    name = "Frozen Udon Noodles",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.HEAT_AND_SERVE),
    description = "Frozen Udon Noodles (frozen pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Tender when heated",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Separate strands gently after heating.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
