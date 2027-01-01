package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.cannedCrabAsSold
import com.onionloop.model.*

internal val cannedCrab = Ingredient(
    name = "Canned Crab",
    aliases = emptyList(),
    category = "Seafood",
    nutritionProfiles = listOf(cannedCrabAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Canned Crab (can or jar)",
    flavour = "Savoury",
    aroma = "Marine",
    texture = "Tender",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Check whether to drain or keep the liquid",
    cookingBehaviour = "Check for bones and use flaked fish in rice bowls or toast.",
    typicalQuantity = "120 g as a main",
    selection = "Can or jar",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Refrigerate unused portions in a covered container",
)
