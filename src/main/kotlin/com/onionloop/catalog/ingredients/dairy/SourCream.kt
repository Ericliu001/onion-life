package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.sourCreamAsSold
import com.onionloop.model.*

internal val sourCream = Ingredient(
    name = "Sour Cream",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(sourCreamAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sour Cream (chilled pack)",
    flavour = "Rich",
    aroma = "Milky",
    texture = "Soft",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Stir in off heat for a smoother sauce.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
