package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.pankoDry
import com.onionloop.model.*

internal val panko = Ingredient(
    name = "Panko",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(pankoDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Panko (shelf-stable pack)",
    flavour = "Mild",
    aroma = "Mild grain",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Sprinkle on top of a bake or use for breading.",
    typicalQuantity = "Use the labelled serving as a guide",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
