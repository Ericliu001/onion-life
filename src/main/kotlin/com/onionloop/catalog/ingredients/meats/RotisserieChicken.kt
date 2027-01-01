package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.rotisserieChickenCooked
import com.onionloop.model.*

internal val rotisserieChicken = Ingredient(
    name = "Rotisserie Chicken",
    aliases = listOf("Roast Chicken"),
    category = "Meat",
    nutritionProfiles = listOf(rotisserieChickenCooked),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Rotisserie Chicken (chilled pack)",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Firm",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Portion the cooked food",
    cookingBehaviour = "Already cooked. Prolonged heating can dry out the meat.",
    typicalQuantity = "120 g as a main",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
