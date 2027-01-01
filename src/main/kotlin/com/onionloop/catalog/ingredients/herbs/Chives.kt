package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.chivesRaw
import com.onionloop.model.*

internal val chives = Ingredient(
    name = "Chives",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(chivesRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Chives (loose or packaged)",
    flavour = "Fresh",
    aroma = "Mild onion",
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
