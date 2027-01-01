package com.onionloop.catalog.ingredients.sweeteners

import com.onionloop.catalog.nutrition.sweeteners.honeyAsSold
import com.onionloop.model.*

internal val honey = Ingredient(
    name = "Honey",
    aliases = emptyList(),
    category = "Sweetener",
    nutritionProfiles = listOf(honeyAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Honey (shelf-stable pack)",
    flavour = "Sweet",
    aroma = "Floral",
    texture = "Varies by preparation",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Stir into dressings or brush on late in cooking.",
    typicalQuantity = "1 tsp to start",
    selection = "Shelf-stable pack",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal and keep dry",
)
