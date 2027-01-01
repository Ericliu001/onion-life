package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.fishSauceAsSold
import com.onionloop.model.*

internal val fishSauce = Ingredient(
    name = "Fish Sauce",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(fishSauceAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fermented fish seasoning",
    flavour = "Salty",
    aroma = "Pungent",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Measure sparingly",
    cookingBehaviour = "Aroma softens with cooking",
    typicalQuantity = "5 ml per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Add gradually",
)
