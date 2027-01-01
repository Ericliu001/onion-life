package com.onionloop.catalog.ingredients.nutsandseeds

import com.onionloop.catalog.nutrition.nutsandseeds.almondsDry
import com.onionloop.model.*

internal val almonds = Ingredient(
    name = "Almonds",
    aliases = emptyList(),
    category = "NutAndSeed",
    nutritionProfiles = listOf(almondsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Tree nut kernels",
    flavour = "Mild",
    aroma = "Nutty",
    texture = "Crunchy",
    edibleParts = "Kernels",
    preparation = "Chop or slice",
    cookingBehaviour = "Toast quickly",
    typicalQuantity = "20 g per serving",
    selection = "Fresh sealed pack",
    storage = "Keep cool and airtight",
    precautions = "Check for nut allergies",
    notes = "Cool before chopping toasted nuts",
)
