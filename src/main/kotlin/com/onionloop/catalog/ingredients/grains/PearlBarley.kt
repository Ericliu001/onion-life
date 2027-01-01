package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.pearlBarleyDry
import com.onionloop.model.*

internal val pearlBarley = Ingredient(
    name = "Pearl Barley",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(pearlBarleyDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Pearl Barley (shelf-stable pack)",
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
