package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.chineseBroccoliRaw
import com.onionloop.model.*

internal val chineseBroccoli = Ingredient(
    name = "Chinese Broccoli",
    aliases = listOf("Gai Lan"),
    category = "Vegetable",
    nutritionProfiles = listOf(chineseBroccoliRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Chinese Broccoli (loose or packaged)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cook in a wide pan and drain extra liquid before seasoning.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
