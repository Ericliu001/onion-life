package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.mustardGreensRaw
import com.onionloop.model.*

internal val mustardGreens = Ingredient(
    name = "Mustard Greens",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(mustardGreensRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Mustard Greens (loose or packaged)",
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
