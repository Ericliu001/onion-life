package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.jasmineRiceCooked
import com.onionloop.catalog.nutrition.grains.jasmineRiceDry
import com.onionloop.model.*

internal val jasmineRice = Ingredient(
    name = "Jasmine Rice",
    aliases = emptyList(),
    category = "Grain",
    nutritionProfiles = listOf(jasmineRiceDry, jasmineRiceCooked),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Fragrant long grain rice",
    flavour = "Mildly sweet",
    aroma = "Floral",
    texture = "Soft",
    edibleParts = "Grains",
    preparation = "Rinse gently and drain",
    cookingBehaviour = "Grains cling lightly",
    typicalQuantity = "75 g dry per serving",
    selection = "Dry intact pack",
    storage = "Store airtight in a cool dry pantry",
    precautions = "Follow pack cooking directions",
    notes = "Rest covered before fluffing",
)
