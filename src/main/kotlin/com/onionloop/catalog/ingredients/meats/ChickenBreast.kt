package com.onionloop.catalog.ingredients.meats

import com.onionloop.model.*

internal val chickenBreast = Ingredient(
    name = "Chicken Breast",
    aliases = emptyList(),
    category = "Meat",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Lean poultry cut",
    flavour = "Mild",
    aroma = "Savoury",
    texture = "Fibrous",
    edibleParts = "Muscle",
    preparation = "Trim and portion evenly",
    cookingBehaviour = "Dries out with prolonged cooking",
    typicalQuantity = "150 g per serving",
    selection = "Intact chilled pack",
    storage = "Keep chilled",
    precautions = "Separate raw juices from ready-to-eat food",
    notes = "Check doneness with a thermometer",
)
