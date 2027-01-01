package com.onionloop.catalog.ingredients.grains

import com.onionloop.model.*

internal val brownRice = Ingredient(
    name = "Brown Rice",
    aliases = emptyList(),
    category = "Grain",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Whole rice grain",
    flavour = "Nutty",
    aroma = "Toasty",
    texture = "Chewy",
    edibleParts = "Grain",
    preparation = "Rinse and drain",
    cookingBehaviour = "Absorbs water and swells",
    typicalQuantity = "60 g dry per serving",
    selection = "Dry intact grains",
    storage = "Store dry grain airtight",
    precautions = "Cool leftovers promptly",
    notes = "Rest covered after cooking",
)
