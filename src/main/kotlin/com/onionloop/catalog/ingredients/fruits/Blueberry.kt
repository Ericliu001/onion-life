package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.blueberryRaw
import com.onionloop.model.*

internal val blueberry = Ingredient(
    name = "Blueberry",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(blueberryRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Small blue berry",
    flavour = "Sweet and tangy",
    aroma = "Fruity",
    texture = "Plump",
    edibleParts = "Whole berry",
    preparation = "Rinse and drain",
    cookingBehaviour = "Bursts during baking",
    typicalQuantity = "60 g per serving",
    selection = "Dry plump berries",
    storage = "Refrigerate unwashed",
    precautions = "Wash before cutting",
    notes = "Fold gently into batter",
)
