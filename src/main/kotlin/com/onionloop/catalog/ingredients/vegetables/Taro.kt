package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.taroRaw
import com.onionloop.model.*

internal val taro = Ingredient(
    name = "Taro",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(taroRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Taro (loose or packaged)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Firm",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cut into similar sized pieces before roasting or simmering.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Store whole in a cool place and refrigerate once cut",
    precautions = "Never serve raw. Cook thoroughly.",
    notes = "Cover cut portions and refrigerate",
)
