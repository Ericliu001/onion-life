package com.onionloop.catalog.ingredients.mushrooms

import com.onionloop.catalog.nutrition.mushrooms.enokiMushroomRaw
import com.onionloop.model.*

internal val enokiMushroom = Ingredient(
    name = "Enoki Mushroom",
    aliases = emptyList(),
    category = "Mushroom",
    nutritionProfiles = listOf(enokiMushroomRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Enoki Mushroom (loose or packaged)",
    flavour = "Savoury",
    aroma = "Earthy",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Portion before cooking",
    cookingBehaviour = "Cook thoroughly in small batches so moisture can evaporate.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
