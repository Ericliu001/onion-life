package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.worcestershireSauceAsSold
import com.onionloop.model.*

internal val worcestershireSauce = Ingredient(
    name = "Worcestershire Sauce",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(worcestershireSauceAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Worcestershire Sauce (shelf-stable pack)",
    flavour = "Savoury",
    aroma = "Depends on seasoning",
    texture = "Variable consistency",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure and adjust to taste",
    cookingBehaviour = "Taste before adding salt and thin with a little cooking liquid.",
    typicalQuantity = "1 tsp to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Check refrigeration instructions after opening",
)
