package com.onionloop.catalog.ingredients.sweeteners

import com.onionloop.catalog.nutrition.sweeteners.sugarAsSold
import com.onionloop.model.*

internal val sugar = Ingredient(
    name = "Sugar",
    aliases = emptyList(),
    category = "Sweetener",
    nutritionProfiles = listOf(sugarAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Granulated sucrose",
    flavour = "Sweet",
    aroma = "Neutral",
    texture = "Crystalline",
    edibleParts = "Crystals",
    preparation = "Measure dry",
    cookingBehaviour = "Caramelises under heat",
    typicalQuantity = "1 tsp to start",
    selection = "Free flowing",
    storage = "Seal airtight",
    precautions = "Hot syrup sticks to skin",
    notes = "Dissolve for smooth sauces",
)
