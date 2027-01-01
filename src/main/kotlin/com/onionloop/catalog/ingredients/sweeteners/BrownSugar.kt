package com.onionloop.catalog.ingredients.sweeteners

import com.onionloop.catalog.nutrition.sweeteners.brownSugarAsSold
import com.onionloop.model.*

internal val brownSugar = Ingredient(
    name = "Brown Sugar",
    aliases = emptyList(),
    category = "Sweetener",
    nutritionProfiles = listOf(brownSugarAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sugar with molasses",
    flavour = "Sweet",
    aroma = "Caramel",
    texture = "Moist grains",
    edibleParts = "Crystals",
    preparation = "Break up lumps",
    cookingBehaviour = "Melts and caramelises",
    typicalQuantity = "5 g per serving",
    selection = "Intact dry pack",
    storage = "Store sealed in pantry",
    precautions = "Hot sugar can burn",
    notes = "Adds moisture to cookies",
)
