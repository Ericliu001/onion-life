package com.onionloop.catalog.ingredients.cookingfats

import com.onionloop.model.*

internal val sesameOil = Ingredient(
    name = "Sesame Oil",
    aliases = listOf("Toasted Sesame Oil"),
    category = "CookingFat",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Toasted seed oil",
    flavour = "Nutty",
    aroma = "Toasted",
    texture = "Fluid",
    edibleParts = "Oil",
    preparation = "Drizzle sparingly",
    cookingBehaviour = "Aroma fades over high heat",
    typicalQuantity = "3 ml per serving",
    selection = "Sealed fresh bottle",
    storage = "Store capped away from heat and light",
    precautions = "Avoid heating to smoking",
    notes = "Use as a finishing oil",
)
