package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.freshFigRaw
import com.onionloop.model.*

internal val freshFig = Ingredient(
    name = "Fresh Fig",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(freshFigRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fresh Fig (loose or packaged)",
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
