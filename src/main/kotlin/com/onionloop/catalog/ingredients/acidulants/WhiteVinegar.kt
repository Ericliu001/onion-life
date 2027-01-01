package com.onionloop.catalog.ingredients.acidulants

import com.onionloop.catalog.nutrition.acidulants.whiteVinegarAsSold
import com.onionloop.model.*

internal val whiteVinegar = Ingredient(
    name = "White Vinegar",
    aliases = emptyList(),
    category = "Acidulant",
    nutritionProfiles = listOf(whiteVinegarAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Clear culinary vinegar",
    flavour = "Sour",
    aroma = "Sharp",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure sparingly",
    cookingBehaviour = "Sharp aroma mellows",
    typicalQuantity = "5 ml per serving",
    selection = "Sealed bottle",
    storage = "Keep capped in pantry",
    precautions = "Use food grade vinegar",
    notes = "Useful in dressings",
)
