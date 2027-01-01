package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.mungBeanSproutsRaw
import com.onionloop.model.*

internal val mungBeanSprouts = Ingredient(
    name = "Mung Bean Sprouts",
    aliases = listOf("Bean Sprouts"),
    category = "Vegetable",
    nutritionProfiles = listOf(mungBeanSproutsRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Mung Bean Sprouts (loose or packaged)",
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
