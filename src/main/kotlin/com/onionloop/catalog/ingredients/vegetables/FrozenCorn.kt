package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.frozenCornUnprepared
import com.onionloop.model.*

internal val frozenCorn = Ingredient(
    name = "Frozen Corn",
    aliases = listOf("Frozen Sweetcorn", "Sweetcorn"),
    category = "Vegetable",
    nutritionProfiles = listOf(frozenCornUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Yellow kernels",
    flavour = "Sweet",
    aroma = "Corn-like",
    texture = "Juicy",
    edibleParts = "Kernels",
    preparation = "Measure from frozen",
    cookingBehaviour = "Brown once moisture evaporates",
    typicalQuantity = "75 g per serving",
    selection = "Intact frozen pack",
    storage = "Keep frozen",
    precautions = "Cook according to pack directions",
    notes = "Drain well for fritters",
)
