package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.driedThymeDry
import com.onionloop.model.*

internal val driedThyme = Ingredient(
    name = "Dried Thyme",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(driedThymeDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Dried Thyme (shelf-stable pack)",
    flavour = "Aromatic",
    aroma = "Woodsy",
    texture = "Varies with cut",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Add in small amounts and adjust after tasting.",
    typicalQuantity = "A pinch to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
