package com.onionloop.catalog.ingredients.cookingfats

import com.onionloop.catalog.nutrition.canolaOilPlain
import com.onionloop.model.*

internal val canolaOil = Ingredient(
    name = "Canola Oil",
    aliases = listOf("Rapeseed Oil", "Cooking Oil"),
    category = "CookingFat",
    nutritionProfiles = listOf(canolaOilPlain),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Neutral seed oil",
    flavour = "Mild",
    aroma = "Neutral",
    texture = "Fluid",
    edibleParts = "Oil",
    preparation = "Measure into pan",
    cookingBehaviour = "Spreads thinly when warm",
    typicalQuantity = "10 ml per serving",
    selection = "Sealed fresh bottle",
    storage = "Store capped away from heat and light",
    precautions = "Avoid heating to smoking",
    notes = "Useful when a neutral taste is wanted",
)
