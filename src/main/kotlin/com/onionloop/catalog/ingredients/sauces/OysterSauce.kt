package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.oysterSauceAsSold
import com.onionloop.model.*

internal val oysterSauce = Ingredient(
    name = "Oyster Sauce",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(oysterSauceAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Thick oyster extract sauce",
    flavour = "Sweet and salty",
    aroma = "Marine",
    texture = "Syrupy",
    edibleParts = "Sauce",
    preparation = "Stir with water",
    cookingBehaviour = "Glazes as it reduces",
    typicalQuantity = "10 ml per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Taste before adding salt",
)
