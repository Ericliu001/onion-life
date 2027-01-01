package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.sweetPotatoRaw
import com.onionloop.model.*

internal val sweetPotato = Ingredient(
    name = "Sweet Potato",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(sweetPotatoRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Orange root",
    flavour = "Sweet",
    aroma = "Earthy",
    texture = "Dense",
    edibleParts = "Root",
    preparation = "Scrub and cube",
    cookingBehaviour = "Softens and caramelises",
    typicalQuantity = "150 g per serving",
    selection = "Smooth intact skin",
    storage = "Cool dry dark place",
    precautions = "Wash before cutting",
    notes = "Spread out to brown",
)
