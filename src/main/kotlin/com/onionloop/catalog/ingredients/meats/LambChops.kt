package com.onionloop.catalog.ingredients.meats

import com.onionloop.model.*

internal val lambChops = Ingredient(
    name = "Lamb Chops",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = emptyList(),
    nutritionUnavailableReason = "No verified matching composition record for this form. Supply a package label if available.",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Lamb Chops (loose or packaged)",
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
