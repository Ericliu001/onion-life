package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.nutrition.spices.groundTurmericDry
import com.onionloop.model.*

internal val groundTurmeric = Ingredient(
    name = "Ground Turmeric",
    aliases = emptyList(),
    category = "Spice",
    nutritionProfiles = listOf(groundTurmericDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Powdered rhizome",
    flavour = "Bitter",
    aroma = "Earthy",
    texture = "Fine",
    edibleParts = "Powder",
    preparation = "Measure sparingly",
    cookingBehaviour = "Colours fats golden",
    typicalQuantity = "0.25 tsp per serving",
    selection = "Sealed aromatic powder",
    storage = "Keep airtight away from light and heat",
    precautions = "Avoid scorching in hot oil",
    notes = "Can stain utensils",
)
