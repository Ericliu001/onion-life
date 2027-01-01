package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.orangeRaw
import com.onionloop.model.*

internal val orange = Ingredient(
    name = "Orange",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(orangeRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Round citrus",
    flavour = "Sweet and tart",
    aroma = "Citrusy",
    texture = "Juicy",
    edibleParts = "Segments and zest",
    preparation = "Zest before peeling",
    cookingBehaviour = "Juice concentrates when reduced",
    typicalQuantity = "130 g per serving",
    selection = "Unbruised and fragrant",
    storage = "Refrigerate when ripe",
    precautions = "Wash before cutting",
    notes = "Avoid bitter white pith",
)
