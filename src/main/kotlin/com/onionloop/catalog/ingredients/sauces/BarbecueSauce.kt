package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.barbecueSauceAsSold
import com.onionloop.model.*

internal val barbecueSauce = Ingredient(
    name = "Barbecue Sauce",
    aliases = listOf("BBQ Sauce"),
    category = "Sauce",
    nutritionProfiles = listOf(barbecueSauceAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Barbecue Sauce (shelf-stable pack)",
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
