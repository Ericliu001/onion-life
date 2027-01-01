package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.peeledGarlicRaw
import com.onionloop.model.*

internal val peeledGarlic = Ingredient(
    name = "Peeled Garlic",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(peeledGarlicRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Peeled Garlic (loose or packaged)",
    flavour = "Aromatic",
    aroma = "Vegetal",
    texture = "Varies with cut",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Chop finely and add to a dressing or cook gently in oil.",
    typicalQuantity = "A small amount to taste",
    selection = "Loose or packaged",
    storage = "Store unopened in a cool dry place",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
