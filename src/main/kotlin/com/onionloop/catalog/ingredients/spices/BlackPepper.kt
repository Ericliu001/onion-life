package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.blackPepperDry
import com.onionloop.model.*

internal val blackPepper = Ingredient(
    name = "Black Pepper",
    aliases = listOf("Ground Black Pepper"),
    category = "Spice",
    nutritionProfiles = listOf(blackPepperDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground peppercorns",
    flavour = "Hot",
    aroma = "Woody",
    texture = "Gritty",
    edibleParts = "Ground spice",
    preparation = "Grind or measure",
    cookingBehaviour = "Aroma fades with long heating",
    typicalQuantity = "0.25 tsp per serving",
    selection = "Sealed aromatic powder",
    storage = "Keep airtight away from light and heat",
    precautions = "Avoid scorching in hot oil",
    notes = "Finish with freshly ground pepper",
)
