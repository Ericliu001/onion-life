package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.endiveRaw
import com.onionloop.model.*

internal val endive = Ingredient(
    name = "Endive",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(endiveRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Endive (loose or packaged)",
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
