package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.seafood.squidRaw
import com.onionloop.model.*

internal val squid = Ingredient(
    name = "Squid",
    aliases = listOf("Calamari"),
    category = "Seafood",
    nutritionProfiles = listOf(squidRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Squid (loose or packaged)",
    flavour = "Savoury",
    aroma = "Marine",
    texture = "Moist",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Portion before cooking",
    cookingBehaviour = "Drain excess surface liquid for better browning.",
    typicalQuantity = "120 g as a main",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Keep raw juices away from ready-to-eat food and verify doneness",
    notes = "Cover cut portions and refrigerate",
)
