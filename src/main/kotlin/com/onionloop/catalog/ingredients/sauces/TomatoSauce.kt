package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.sauces.tomatoSauceAsSold
import com.onionloop.model.*

internal val tomatoSauce = Ingredient(
    name = "Tomato Sauce",
    aliases = listOf("Ketchup"),
    category = "Sauce",
    nutritionProfiles = listOf(tomatoSauceAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Sweet tomato condiment (ketchup). For unsweetened cooking sauce use Canned Tomato Sauce.",
    flavour = "Tangy",
    aroma = "Tomato",
    texture = "Thick",
    edibleParts = "Sauce",
    preparation = "Measure or spoon",
    cookingBehaviour = "Sugars scorch easily",
    typicalQuantity = "15 ml per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Use late in glazes",
)
