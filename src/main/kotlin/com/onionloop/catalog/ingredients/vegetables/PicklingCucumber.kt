package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.picklingCucumberRaw
import com.onionloop.model.*

internal val picklingCucumber = Ingredient(
    name = "Pickling Cucumber",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(picklingCucumberRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Pickling Cucumber (loose or packaged)",
    flavour = "Fresh",
    aroma = "Vegetal",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Slice thinly and dress just before serving.",
    typicalQuantity = "80 g as a side",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
