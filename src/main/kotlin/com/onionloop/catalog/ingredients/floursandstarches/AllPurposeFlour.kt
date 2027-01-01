package com.onionloop.catalog.ingredients.floursandstarches

import com.onionloop.catalog.nutrition.floursandstarches.allPurposeFlourDry
import com.onionloop.model.*

internal val allPurposeFlour = Ingredient(
    name = "All Purpose Flour",
    aliases = listOf("Plain Flour", "All-Purpose Flour"),
    category = "FlourAndStarch",
    nutritionProfiles = listOf(allPurposeFlourDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Milled wheat",
    flavour = "Mild",
    aroma = "Wheaty",
    texture = "Powdery",
    edibleParts = "Flour",
    preparation = "Weigh and sift",
    cookingBehaviour = "Thickens liquid when heated",
    typicalQuantity = "30 g per serving",
    selection = "Dry intact pack",
    storage = "Keep sealed in a dry pantry",
    precautions = "Cook flour before eating",
    notes = "Mix with cold liquid to avoid lumps",
)
