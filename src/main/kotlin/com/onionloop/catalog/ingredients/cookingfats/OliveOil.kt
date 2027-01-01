package com.onionloop.catalog.ingredients.cookingfats

import com.onionloop.catalog.nutrition.cookingfats.oliveOilAsSold
import com.onionloop.model.*

internal val oliveOil = Ingredient(
    name = "Olive Oil",
    aliases = emptyList(),
    category = "CookingFat",
    nutritionProfiles = listOf(oliveOilAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Oil pressed from olives",
    flavour = "Fruity",
    aroma = "Grassy",
    texture = "Smooth",
    edibleParts = "Oil",
    preparation = "Measure before heating",
    cookingBehaviour = "Spreads readily when warm",
    typicalQuantity = "5 to 10 ml per serving",
    selection = "Fresh sealed bottle",
    storage = "Keep cool and dark",
    precautions = "Avoid overheating",
    notes = "Use a thin film",
)
