package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.lemonRaw
import com.onionloop.model.*

internal val lemon = Ingredient(
    name = "Lemon",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(lemonRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Yellow citrus",
    flavour = "Sour",
    aroma = "Citrusy",
    texture = "Juicy",
    edibleParts = "Juice and zest",
    preparation = "Wash before zesting",
    cookingBehaviour = "Aroma fades with prolonged heat",
    typicalQuantity = "5 ml juice per serving",
    selection = "Heavy for size",
    storage = "Refrigerate",
    precautions = "Avoid bitter white pith",
    notes = "Add zest late",
)
