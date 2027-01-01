package com.onionloop.catalog.ingredients.liquids

import com.onionloop.catalog.nutrition.liquids.coconutMilkAsSold
import com.onionloop.model.*

internal val coconutMilk = Ingredient(
    name = "Coconut Milk",
    aliases = emptyList(),
    category = "Liquid",
    nutritionProfiles = listOf(coconutMilkAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Coconut flesh emulsion",
    flavour = "Sweet",
    aroma = "Tropical",
    texture = "Creamy",
    edibleParts = "Liquid and cream",
    preparation = "Stir before measuring",
    cookingBehaviour = "Can separate when boiled",
    typicalQuantity = "100 ml per serving",
    selection = "Sealed carton or can",
    storage = "Refrigerate after opening as labelled",
    precautions = "Check label for allergens",
    notes = "Simmer gently for smooth sauces",
)
