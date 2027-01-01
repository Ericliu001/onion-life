package com.onionloop.catalog.ingredients.acidulants

import com.onionloop.catalog.nutrition.acidulants.riceVinegarPlain
import com.onionloop.model.*

internal val riceVinegar = Ingredient(
    name = "Rice Vinegar",
    aliases = listOf("Rice Wine Vinegar"),
    category = "Acidulant",
    nutritionProfiles = listOf(riceVinegarPlain),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fermented rice vinegar",
    flavour = "Tart",
    aroma = "Lightly acidic",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure before adding",
    cookingBehaviour = "Acidity mellows with cooking",
    typicalQuantity = "1 tsp per serving",
    selection = "Choose unseasoned",
    storage = "Store sealed",
    precautions = "Check for added sugar",
    notes = "Add late for brightness",
)
