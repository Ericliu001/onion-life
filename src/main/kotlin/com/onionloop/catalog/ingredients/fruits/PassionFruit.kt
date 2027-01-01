package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.passionFruitRaw
import com.onionloop.model.*

internal val passionFruit = Ingredient(
    name = "Passion Fruit",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(passionFruitRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Passion Fruit (loose or packaged)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Use ripe pieces in fruit salads or spoon over yogurt.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
