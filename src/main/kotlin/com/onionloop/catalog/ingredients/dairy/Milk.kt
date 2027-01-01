package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.milkAsSold
import com.onionloop.model.*

internal val milk = Ingredient(
    name = "Milk",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(milkAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Whole cow milk",
    flavour = "Slightly sweet",
    aroma = "Creamy",
    texture = "Fluid",
    edibleParts = "Liquid",
    preparation = "Measure cold",
    cookingBehaviour = "Scorches over high heat",
    typicalQuantity = "100 ml per serving",
    selection = "Pasteurised",
    storage = "Refrigerate",
    precautions = "Contains milk allergens",
    notes = "Stir while warming",
)
