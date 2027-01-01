package com.onionloop.catalog.ingredients.liquids

import com.onionloop.catalog.nutrition.liquids.chickenStockAsSold
import com.onionloop.model.*

internal val chickenStock = Ingredient(
    name = "Chicken Stock",
    aliases = listOf("Chicken Broth"),
    category = "Liquid",
    nutritionProfiles = listOf(chickenStockAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Liquid chicken extract",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure ready-to-use stock",
    cookingBehaviour = "Salt concentrates as it reduces",
    typicalQuantity = "250 ml per serving",
    selection = "Sealed carton or can",
    storage = "Refrigerate after opening as labelled",
    precautions = "Check label for allergens",
    notes = "Season after reducing",
)
