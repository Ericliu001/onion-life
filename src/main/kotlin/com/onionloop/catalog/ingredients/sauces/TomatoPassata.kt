package com.onionloop.catalog.ingredients.sauces

import com.onionloop.model.*

internal val tomatoPassata = Ingredient(
    name = "Tomato Passata",
    aliases = listOf("Passata"),
    category = "Sauce",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Tomato Passata (shelf-stable pack)",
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
