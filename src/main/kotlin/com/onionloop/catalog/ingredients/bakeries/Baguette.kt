package com.onionloop.catalog.ingredients.bakeries

import com.onionloop.catalog.nutrition.bakeries.baguetteAsSold
import com.onionloop.model.*

internal val baguette = Ingredient(
    name = "Baguette",
    aliases = emptyList(),
    category = "Bakery",
    nutritionProfiles = listOf(baguetteAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Baguette (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Depends on seasoning",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Slice or split as needed",
    cookingBehaviour = "Split or slice and toast lightly for sandwiches.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Check refrigeration instructions after opening",
)
