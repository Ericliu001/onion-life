package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.cannedCornDrained
import com.onionloop.model.*

internal val cannedCorn = Ingredient(
    name = "Canned Corn",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(cannedCornDrained),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Canned Corn (can or jar)",
    flavour = "Vegetal",
    aroma = "Vegetal",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Check whether to drain or keep the liquid",
    cookingBehaviour = "Drain before adding to a salad or skillet.",
    typicalQuantity = "80 g as a side",
    selection = "Can or jar",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions in a covered container",
)
