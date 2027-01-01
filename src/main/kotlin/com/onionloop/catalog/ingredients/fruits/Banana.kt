package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.bananaRaw
import com.onionloop.model.*

internal val banana = Ingredient(
    name = "Banana",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(bananaRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Soft tropical fruit",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Creamy",
    edibleParts = "Flesh",
    preparation = "Peel and mash",
    cookingBehaviour = "Thickens baked mixtures",
    typicalQuantity = "100 g per serving",
    selection = "Yellow skin",
    storage = "Ripen at room temperature",
    precautions = "Wash before cutting",
    notes = "Use spotted fruit for baking",
)
