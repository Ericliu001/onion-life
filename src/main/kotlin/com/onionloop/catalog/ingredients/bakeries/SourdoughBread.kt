package com.onionloop.catalog.ingredients.bakeries

import com.onionloop.model.*

internal val sourdoughBread = Ingredient(
    name = "Sourdough Bread",
    aliases = emptyList(),
    category = "Bakery",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sourdough Bread (shelf-stable pack)",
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
