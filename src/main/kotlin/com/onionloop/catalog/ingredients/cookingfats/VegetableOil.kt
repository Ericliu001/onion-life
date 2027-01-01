package com.onionloop.catalog.ingredients.cookingfats

import com.onionloop.catalog.nutrition.cookingfats.vegetableOilAsSold
import com.onionloop.model.*

internal val vegetableOil = Ingredient(
    name = "Vegetable Oil",
    aliases = emptyList(),
    category = "CookingFat",
    nutritionProfiles = listOf(vegetableOilAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Blended plant oil",
    flavour = "Neutral",
    aroma = "Mild",
    texture = "Fluid",
    edibleParts = "Oil",
    preparation = "Measure before frying",
    cookingBehaviour = "Transfers heat to food surfaces",
    typicalQuantity = "10 ml per serving",
    selection = "Sealed fresh bottle",
    storage = "Store capped away from heat and light",
    precautions = "Avoid heating to smoking",
    notes = "Blend varies by brand",
)
