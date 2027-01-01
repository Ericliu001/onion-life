package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.sweetCornRaw
import com.onionloop.model.*

internal val sweetCorn = Ingredient(
    name = "Sweet Corn",
    aliases = listOf("Corn on the Cob"),
    category = "Vegetable",
    nutritionProfiles = listOf(sweetCornRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Sweet Corn (loose or packaged)",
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
