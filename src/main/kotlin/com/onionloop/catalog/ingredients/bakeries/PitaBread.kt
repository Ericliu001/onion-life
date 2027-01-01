package com.onionloop.catalog.ingredients.bakeries

import com.onionloop.catalog.nutrition.bakeries.pitaBreadAsSold
import com.onionloop.model.*

internal val pitaBread = Ingredient(
    name = "Pita Bread",
    aliases = listOf("Pitta Bread"),
    category = "Bakery",
    nutritionProfiles = listOf(pitaBreadAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Pita Bread (shelf-stable pack)",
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
