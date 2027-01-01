package com.onionloop.catalog.ingredients.sauces

import com.onionloop.model.*

internal val chiliCrisp = Ingredient(
    name = "Chili Crisp",
    aliases = listOf("Chilli Crisp"),
    category = "Sauce",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Chili Crisp (shelf-stable pack)",
    flavour = "Savoury",
    aroma = "Depends on seasoning",
    texture = "Variable consistency",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure and adjust to taste",
    cookingBehaviour = "Taste before adding salt and thin with a little cooking liquid.",
    typicalQuantity = "A small amount to taste",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Check refrigeration instructions after opening",
)
