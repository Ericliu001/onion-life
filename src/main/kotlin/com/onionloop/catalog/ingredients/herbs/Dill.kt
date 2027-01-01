package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.dillRaw
import com.onionloop.model.*

internal val dill = Ingredient(
    name = "Dill",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(dillRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Dill (loose or packaged)",
    flavour = "Fresh",
    aroma = "Fresh anise",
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
