package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.frozenBeefPattiesUnprepared
import com.onionloop.model.*

internal val frozenBeefPatties = Ingredient(
    name = "Frozen Beef Patties",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(frozenBeefPattiesUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Frozen Beef Patties (frozen pack)",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Moist",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Follow thawing instructions before cooking",
    cookingBehaviour = "Check package thawing directions before portioning for cooking.",
    typicalQuantity = "120 g as a main",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Keep raw juices away from ready-to-eat food and verify doneness",
    notes = "Reseal remaining frozen portions",
)
