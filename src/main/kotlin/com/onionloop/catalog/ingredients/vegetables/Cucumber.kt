package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.cucumberRaw
import com.onionloop.model.*

internal val cucumber = Ingredient(
    name = "Cucumber",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(cucumberRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Long salad vegetable",
    flavour = "Mild",
    aroma = "Fresh",
    texture = "Crunchy",
    edibleParts = "Skin and flesh",
    preparation = "Trim and slice",
    cookingBehaviour = "Releases water",
    typicalQuantity = "80 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Scoop out watery centres for dips",
)
