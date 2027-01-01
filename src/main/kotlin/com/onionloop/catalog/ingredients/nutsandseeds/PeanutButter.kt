package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.peanutButterAsSold
import com.onionloop.model.*

internal val peanutButter = Ingredient(
    name = "Peanut Butter",
    aliases = emptyList(),
    category = "NutAndSeed",
    nutritionProfiles = listOf(peanutButterAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Ground peanut spread",
    flavour = "Nutty",
    aroma = "Roasted",
    texture = "Thick",
    edibleParts = "Spread",
    preparation = "Stir separated oil back in",
    cookingBehaviour = "Loosens when warmed",
    typicalQuantity = "20 g per serving",
    selection = "Fresh sealed pack",
    storage = "Keep cool and airtight",
    precautions = "Check for nut allergies",
    notes = "Whisk in water gradually for sauce",
)
