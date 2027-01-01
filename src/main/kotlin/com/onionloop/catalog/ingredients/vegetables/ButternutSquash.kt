package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.butternutSquashRaw
import com.onionloop.model.*

internal val butternutSquash = Ingredient(
    name = "Butternut Squash",
    aliases = listOf("Butternut Pumpkin"),
    category = "Vegetable",
    nutritionProfiles = listOf(butternutSquashRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Butternut Squash (loose or packaged)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Firm",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cut into similar sized pieces before roasting or simmering.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Store whole in a cool place and refrigerate once cut",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
