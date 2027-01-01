package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.appleRaw
import com.onionloop.model.*

internal val apple = Ingredient(
    name = "Apple",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(appleRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Orchard fruit",
    flavour = "Sweet and tart",
    aroma = "Floral",
    texture = "Crisp",
    edibleParts = "Flesh and skin",
    preparation = "Core and slice",
    cookingBehaviour = "Softens when baked",
    typicalQuantity = "150 g per serving",
    selection = "Unbruised and fragrant",
    storage = "Refrigerate when ripe",
    precautions = "Wash before cutting",
    notes = "Tart varieties balance sweet fillings",
)
