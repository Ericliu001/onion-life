package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.shallotRaw
import com.onionloop.model.*

internal val shallot = Ingredient(
    name = "Shallot",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(shallotRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Shallot (loose or packaged)",
    flavour = "Aromatic",
    aroma = "Vegetal",
    texture = "Varies with cut",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Chop finely and add to a dressing or cook gently in oil.",
    typicalQuantity = "A small amount to taste",
    selection = "Loose or packaged",
    storage = "Store whole in a cool place and refrigerate once cut",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
