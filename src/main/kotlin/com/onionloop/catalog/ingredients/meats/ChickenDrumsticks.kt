package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.chickenDrumsticksRaw
import com.onionloop.model.*

internal val chickenDrumsticks = Ingredient(
    name = "Chicken Drumsticks",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(chickenDrumsticksRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Chicken Drumsticks (loose or packaged)",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Firm",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Portion before cooking",
    cookingBehaviour = "Allow room around each piece for even browning.",
    typicalQuantity = "120 g as a main",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Keep raw juices away from ready-to-eat food and verify doneness",
    notes = "Cover cut portions and refrigerate",
)
