package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.redOnionRaw
import com.onionloop.model.*

internal val redOnion = Ingredient(
    name = "Red Onion",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(redOnionRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Purple layered bulb",
    flavour = "Sharp and sweet",
    aroma = "Sulphurous",
    texture = "Crunchy",
    edibleParts = "Bulb",
    preparation = "Peel and slice thinly",
    cookingBehaviour = "Loses colour and bite",
    typicalQuantity = "25 g per serving",
    selection = "Tight dry skin",
    storage = "Cool dry ventilated place",
    precautions = "Wash before cutting",
    notes = "Soak slices briefly to mellow",
)
