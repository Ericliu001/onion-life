package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.model.*

internal val saladMix = Ingredient(
    name = "Salad Mix",
    aliases = listOf("Mixed Salad Leaves"),
    category = "Vegetable",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "Recipe or blend varies. Supply the label for the measured preparation state.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Salad Mix (loose or packaged)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Leafy",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Separate thick stems from leaves for more even cooking.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
