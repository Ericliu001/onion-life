package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.limeJuice
import com.onionloop.catalog.nutrition.fruits.limeRaw
import com.onionloop.model.*

internal val lime = Ingredient(
    name = "Lime",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(limeRaw, limeJuice),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Green citrus",
    flavour = "Sour",
    aroma = "Citrusy",
    texture = "Juicy",
    edibleParts = "Juice and zest",
    preparation = "Roll then halve and squeeze",
    cookingBehaviour = "Loses fresh aroma",
    typicalQuantity = "10 ml per serving",
    selection = "Unbruised and fragrant",
    storage = "Refrigerate when ripe",
    precautions = "Wash before cutting",
    notes = "Add juice at the end",
)
