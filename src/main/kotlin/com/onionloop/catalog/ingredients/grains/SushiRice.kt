package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.sushiRiceDry
import com.onionloop.model.*

internal val sushiRice = Ingredient(
    name = "Sushi Rice",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(sushiRiceDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Sushi Rice (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure dry before cooking",
    cookingBehaviour = "Measure dry before cooking and allow for expansion.",
    typicalQuantity = "60 g dry as a starting portion",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
