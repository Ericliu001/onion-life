package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.redChiliRaw
import com.onionloop.model.*

internal val redChili = Ingredient(
    name = "Red Chili",
    aliases = listOf("Red Chilli"),
    category = "Vegetable",
    nutritionProfiles = listOf(redChiliRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Red Chili (loose or packaged)",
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
