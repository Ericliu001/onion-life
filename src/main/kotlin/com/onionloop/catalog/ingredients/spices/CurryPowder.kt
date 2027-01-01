package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.curryPowderDry
import com.onionloop.model.*

internal val curryPowder = Ingredient(
    name = "Curry Powder",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(curryPowderDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Mixed ground spices",
    flavour = "Spiced",
    aroma = "Warm",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Stir briefly into warm oil",
    cookingBehaviour = "Releases aroma in fat",
    typicalQuantity = "1 tsp per serving",
    selection = "Sealed aromatic powder",
    storage = "Keep airtight away from light and heat",
    precautions = "Avoid scorching in hot oil",
    notes = "Check blend for heat level",
)
