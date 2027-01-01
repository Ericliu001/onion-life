package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.peanutsDry
import com.onionloop.model.*

internal val peanuts = Ingredient(
    name = "Peanuts",
    aliases = emptyList(),
    category = "NutAndSeed",
    nutritionProfiles = listOf(peanutsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Shelled legumes sold as nuts",
    flavour = "Rich",
    aroma = "Nutty",
    texture = "Crunchy",
    edibleParts = "Kernels",
    preparation = "Crush coarsely",
    cookingBehaviour = "Deepen in flavour when toasted",
    typicalQuantity = "20 g per serving",
    selection = "Fresh sealed pack",
    storage = "Keep cool and airtight",
    precautions = "Check for nut allergies",
    notes = "Use unsalted for seasoning control",
)
