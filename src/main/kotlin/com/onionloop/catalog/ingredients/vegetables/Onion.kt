package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.model.*

internal val onion = Ingredient(
    name = "Onion",
    aliases = listOf("Brown Onion", "Yellow Onion"),
    category = "Vegetable",
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Layered bulb",
    flavour = "Sharp",
    aroma = "Pungent",
    texture = "Crisp",
    edibleParts = "Bulb",
    preparation = "Peel and dice",
    cookingBehaviour = "Sweetens as it browns",
    typicalQuantity = "50 g per serving",
    selection = "Dry papery skin",
    storage = "Cool dry ventilated place",
    precautions = "Wash before cutting",
    notes = "Slice across the grain for softer strands",
)
