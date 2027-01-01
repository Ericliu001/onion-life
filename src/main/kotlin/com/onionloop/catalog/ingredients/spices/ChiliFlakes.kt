package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.chiliFlakesDry
import com.onionloop.model.*

internal val chiliFlakes = Ingredient(
    name = "Chili Flakes",
    aliases = listOf("Chilli Flakes"),
    category = "Spice",
    nutritionProfiles = listOf(chiliFlakesDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Crushed dried peppers",
    flavour = "Hot",
    aroma = "Fruity",
    texture = "Flaky",
    edibleParts = "Flakes",
    preparation = "Sprinkle sparingly",
    cookingBehaviour = "Heat spreads through oil",
    typicalQuantity = "0.125 tsp per serving",
    selection = "Bright dry flakes",
    storage = "Store sealed and dry",
    precautions = "Avoid touching eyes after handling",
    notes = "Strength varies by batch",
)
