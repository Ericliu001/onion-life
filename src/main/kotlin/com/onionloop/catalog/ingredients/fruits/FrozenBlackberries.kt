package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.frozenBlackberriesUnprepared
import com.onionloop.model.*

internal val frozenBlackberries = Ingredient(
    name = "Frozen Blackberries",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(frozenBlackberriesUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Blackberries (frozen pack)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Check whether to cook from frozen",
    cookingBehaviour = "Use the released juice in a fruit sauce or oat topping.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Reseal remaining frozen portions",
)
