package com.onionloop.catalog.ingredients.acidulants

import com.onionloop.catalog.nutrition.acidulants.appleCiderVinegarAsSold
import com.onionloop.model.*

internal val appleCiderVinegar = Ingredient(
    name = "Apple Cider Vinegar",
    aliases = emptyList(),
    category = "Acidulant",
    nutritionProfiles = listOf(appleCiderVinegarAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Fermented apple vinegar",
    flavour = "Tangy",
    aroma = "Fruity",
    texture = "Thin",
    edibleParts = "Liquid",
    preparation = "Whisk with oil",
    cookingBehaviour = "Fruity aroma fades with prolonged heating",
    typicalQuantity = "5 ml per serving",
    selection = "Sealed bottle",
    storage = "Keep capped in pantry",
    precautions = "Use food grade vinegar",
    notes = "Balance rich sauces",
)
