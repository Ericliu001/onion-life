package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.sesameSeedsDry
import com.onionloop.model.*

internal val sesameSeeds = Ingredient(
    name = "Sesame Seeds",
    aliases = emptyList(),
    category = "NutAndSeed",
    nutritionProfiles = listOf(sesameSeedsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Small oil-rich seeds",
    flavour = "Nutty",
    aroma = "Toasty",
    texture = "Crunchy",
    edibleParts = "Seeds",
    preparation = "Measure before heating",
    cookingBehaviour = "Brown rapidly",
    typicalQuantity = "1 tsp per serving",
    selection = "Fresh aroma",
    storage = "Store cool and sealed",
    precautions = "Sesame allergen",
    notes = "Move constantly while toasting",
)
