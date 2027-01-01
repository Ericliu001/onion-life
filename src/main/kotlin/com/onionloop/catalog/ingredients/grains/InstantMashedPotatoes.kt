package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.instantMashedPotatoesDry
import com.onionloop.model.*

internal val instantMashedPotatoes = Ingredient(
    name = "Instant Mashed Potatoes",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(instantMashedPotatoesDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.RECONSTITUTE, PreparationRequirement.FOLLOW_PACKAGE),
    description = "Instant Mashed Potatoes (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Starchy",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Reconstitute as directed",
    cookingBehaviour = "Check whether boiling or soaking is required and add seasoning gradually.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Check refrigeration instructions after opening",
)
