package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.bellPepperRaw
import com.onionloop.model.*

internal val bellPepper = Ingredient(
    name = "Bell Pepper",
    aliases = listOf("Capsicum", "Sweet Pepper"),
    category = "Vegetable",
    nutritionProfiles = listOf(bellPepperRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Hollow coloured pepper",
    flavour = "Sweet",
    aroma = "Grassy",
    texture = "Crisp",
    edibleParts = "Flesh and skin",
    preparation = "Remove stalk and core then slice",
    cookingBehaviour = "Blisters over high heat",
    typicalQuantity = "75 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Red peppers are usually sweeter",
)
