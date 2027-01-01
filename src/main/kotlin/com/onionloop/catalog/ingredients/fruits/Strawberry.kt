package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.strawberryRaw
import com.onionloop.model.*

internal val strawberry = Ingredient(
    name = "Strawberry",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(strawberryRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Red berry",
    flavour = "Sweet and tart",
    aroma = "Floral",
    texture = "Juicy",
    edibleParts = "Flesh",
    preparation = "Rinse then hull",
    cookingBehaviour = "Releases juice",
    typicalQuantity = "80 g per serving",
    selection = "Dry bright berries",
    storage = "Refrigerate unwashed",
    precautions = "Wash before cutting",
    notes = "Slice just before serving",
)
