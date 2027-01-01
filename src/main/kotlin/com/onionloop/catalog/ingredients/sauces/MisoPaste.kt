package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.misoPasteAsSold
import com.onionloop.model.*

internal val misoPaste = Ingredient(
    name = "Miso Paste",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(misoPasteAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Miso Paste (shelf-stable pack)",
    flavour = "Savoury",
    aroma = "Fermented soy",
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
