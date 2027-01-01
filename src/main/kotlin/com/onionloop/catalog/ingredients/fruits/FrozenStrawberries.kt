package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.frozenStrawberriesUnprepared
import com.onionloop.model.*

internal val frozenStrawberries = Ingredient(
    name = "Frozen Strawberries",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(frozenStrawberriesUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Frozen Strawberries (frozen pack)",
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
