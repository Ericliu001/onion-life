package com.onionloop.catalog.ingredients.seafood

import com.onionloop.catalog.nutrition.tunaDrained
import com.onionloop.model.*

internal val cannedTuna = Ingredient(
    name = "Canned Tuna",
    aliases = listOf("Tinned Tuna"),
    category = "Seafood",
    nutritionProfiles = listOf(tunaDrained),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cooked tuna in springwater",
    flavour = "Savoury",
    aroma = "Marine",
    texture = "Flaky",
    edibleParts = "Fish",
    preparation = "Drain and flake",
    cookingBehaviour = "Dries out on prolonged heating",
    typicalQuantity = "95 g per serving",
    selection = "Undamaged can",
    storage = "Store unopened in pantry and refrigerate leftovers in a covered container",
    precautions = "Check for bones",
    notes = "Fold into hot pasta at the end",
)
