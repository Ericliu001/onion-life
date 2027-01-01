package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.nutrition.grains.breadAsSold
import com.onionloop.model.*

internal val bread = Ingredient(
    name = "Bread",
    aliases = listOf("Sliced Bread"),
    category = "Grain",
    nutritionProfiles = listOf(breadAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PRECOOKED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Baked wheat loaf",
    flavour = "Mild",
    aroma = "Yeasty",
    texture = "Soft",
    edibleParts = "Slices",
    preparation = "Slice or cube",
    cookingBehaviour = "Toasts and crisps",
    typicalQuantity = "70 g per serving",
    selection = "Fresh intact loaf",
    storage = "Keep sealed or freeze",
    precautions = "Discard mouldy bread",
    notes = "Freeze individual slices",
)
