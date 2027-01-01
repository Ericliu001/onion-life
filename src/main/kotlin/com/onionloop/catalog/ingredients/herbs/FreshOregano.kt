package com.onionloop.catalog.ingredients.herbs

import com.onionloop.model.*

internal val freshOregano = Ingredient(
    name = "Fresh Oregano",
    aliases = emptyList(),
    category = "Herb",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fresh Oregano (loose or packaged)",
    flavour = "Fresh",
    aroma = "Herbal and peppery",
    texture = "Varies with cut",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Chop and scatter over the finished dish.",
    typicalQuantity = "A few leaves",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
