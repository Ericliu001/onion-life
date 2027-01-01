package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.tempehAsSold
import com.onionloop.model.*

internal val tempeh = Ingredient(
    name = "Tempeh",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(tempehAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Tempeh (chilled pack)",
    flavour = "Savoury",
    aroma = "Mild and earthy",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Prepare according to the package",
    cookingBehaviour = "Simmer gently in a seasoned broth.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
