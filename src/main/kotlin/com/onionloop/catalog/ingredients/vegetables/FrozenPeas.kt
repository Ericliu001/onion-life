package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.peasFrozen
import com.onionloop.model.*

internal val frozenPeas = Ingredient(
    name = "Frozen Peas",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(peasFrozen),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen green peas",
    flavour = "Sweet",
    aroma = "Grassy",
    texture = "Tender",
    edibleParts = "Shelled peas",
    preparation = "Measure from frozen",
    cookingBehaviour = "Soften quickly",
    typicalQuantity = "70 g per serving",
    selection = "Intact frozen pack",
    storage = "Keep frozen",
    precautions = "Cook according to pack directions",
    notes = "Add late in a simmer",
)
