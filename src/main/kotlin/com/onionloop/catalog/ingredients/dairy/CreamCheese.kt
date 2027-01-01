package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.creamCheeseAsSold
import com.onionloop.model.*

internal val creamCheese = Ingredient(
    name = "Cream Cheese",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(creamCheeseAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cream Cheese (chilled pack)",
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
