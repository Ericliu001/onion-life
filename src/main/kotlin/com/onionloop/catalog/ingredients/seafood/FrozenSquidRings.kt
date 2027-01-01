package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.frozenSquidRingsUnprepared
import com.onionloop.model.*

internal val frozenSquidRings = Ingredient(
    name = "Frozen Squid Rings",
    aliases = emptyList(),
    category = "Seafood",
    nutritionProfiles = listOf(frozenSquidRingsUnprepared),
    storageType = StorageType.FROZEN,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Frozen Squid Rings (frozen pack)",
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
