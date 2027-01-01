package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.nutrition.herbs.parsleyRaw
import com.onionloop.model.*

internal val parsley = Ingredient(
    name = "Parsley",
    aliases = emptyList(),
    category = "Herb",
    nutritionProfiles = listOf(parsleyRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Leafy green herb",
    flavour = "Fresh",
    aroma = "Grassy",
    texture = "Tender",
    edibleParts = "Leaves and stems",
    preparation = "Chop finely",
    cookingBehaviour = "Loses freshness over heat",
    typicalQuantity = "5 g per serving",
    selection = "Bright unwilted leaves",
    storage = "Refrigerate loosely wrapped",
    precautions = "Rinse and dry before chopping",
    notes = "Reserve leaves to garnish",
)
