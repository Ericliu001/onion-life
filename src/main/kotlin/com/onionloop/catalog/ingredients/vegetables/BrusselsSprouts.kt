package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.brusselsSproutsRaw
import com.onionloop.model.*

internal val brusselsSprouts = Ingredient(
    name = "Brussels Sprouts",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(brusselsSproutsRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Brussels Sprouts (loose or packaged)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Firm",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cut into similar sized pieces before roasting or simmering.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
