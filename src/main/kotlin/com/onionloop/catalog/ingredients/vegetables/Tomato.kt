package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.tomatoRaw
import com.onionloop.model.*

internal val tomato = Ingredient(
    name = "Tomato",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(tomatoRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Juicy salad vegetable",
    flavour = "Sweet and acidic",
    aroma = "Green",
    texture = "Juicy",
    edibleParts = "Flesh and seeds",
    preparation = "Core and chop",
    cookingBehaviour = "Breaks down into sauce",
    typicalQuantity = "100 g per serving",
    selection = "Ripe and fragrant",
    storage = "Ripen at room temperature and refrigerate once cut",
    precautions = "Wash before cutting",
    notes = "Keep juices for dressings",
)
