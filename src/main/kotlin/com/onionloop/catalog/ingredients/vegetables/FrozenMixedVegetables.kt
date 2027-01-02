package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.frozenMixedVegetablesUnprepared
import com.onionloop.model.*

internal val frozenMixedVegetables = Ingredient(
    name = "Frozen Mixed Vegetables",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(frozenMixedVegetablesUnprepared),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.BAG, 1.0, "kg", setOf("AU")),
        PurchaseOption(PackagingType.BAG, 12.0, "oz", setOf("US")),
    ),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.VARIABLE,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Diced vegetable blend",
    flavour = "Mild",
    aroma = "Vegetal",
    texture = "Varied",
    edibleParts = "Prepared pieces",
    preparation = "Portion from frozen",
    cookingBehaviour = "Release steam in the pan",
    typicalQuantity = "120 g per serving",
    selection = "Intact frozen pack",
    storage = "Keep frozen",
    precautions = "Cook according to pack directions",
    notes = "Check blend for seasoning",
)
