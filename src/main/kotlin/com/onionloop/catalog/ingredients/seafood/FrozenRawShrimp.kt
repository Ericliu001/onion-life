package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.frozenRawShrimpUnprepared
import com.onionloop.model.*

internal val frozenRawShrimp = Ingredient(
    name = "Frozen Raw Shrimp",
    aliases = listOf("Frozen Raw Prawns"),
    category = "Seafood",
    nutritionProfiles = listOf(frozenRawShrimpUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Frozen Raw Shrimp (frozen pack)",
    flavour = "Savoury",
    aroma = "Marine",
    texture = "Moist",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Follow thawing instructions before cooking",
    cookingBehaviour = "Check thawing directions and drain excess moisture before browning.",
    typicalQuantity = "120 g as a main",
    selection = "Frozen pack",
    storage = "Keep frozen",
    precautions = "Keep raw juices away from ready-to-eat food and verify doneness",
    notes = "Reseal remaining frozen portions",
)
