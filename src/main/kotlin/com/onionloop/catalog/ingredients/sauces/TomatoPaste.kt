package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.tomatoPasteAsSold
import com.onionloop.model.*

internal val tomatoPaste = Ingredient(
    name = "Tomato Paste",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(tomatoPasteAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Concentrated tomatoes",
    flavour = "Rich",
    aroma = "Tomato",
    texture = "Dense",
    edibleParts = "Paste",
    preparation = "Stir into warm oil",
    cookingBehaviour = "Darkens and sweetens",
    typicalQuantity = "15 g per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Dilute for even mixing",
)
