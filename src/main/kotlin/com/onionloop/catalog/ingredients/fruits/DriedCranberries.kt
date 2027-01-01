package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.driedCranberriesDry
import com.onionloop.model.*

internal val driedCranberries = Ingredient(
    name = "Dried Cranberries",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(driedCranberriesDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Dried Cranberries (shelf-stable pack)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Chewy",
    edibleParts = "Trimmed produce",
    preparation = "Measure before adding",
    cookingBehaviour = "Chop into oats or soften in warm liquid for a sauce.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
