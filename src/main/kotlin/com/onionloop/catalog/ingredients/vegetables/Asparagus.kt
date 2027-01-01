package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.asparagusRaw
import com.onionloop.model.*

internal val asparagus = Ingredient(
    name = "Asparagus",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(asparagusRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Asparagus (loose or packaged)",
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
