package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.nectarineRaw
import com.onionloop.model.*

internal val nectarine = Ingredient(
    name = "Nectarine",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(nectarineRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Nectarine (loose or packaged)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Moist",
    edibleParts = "Flesh without stone",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Use ripe pieces in fruit salads or spoon over yogurt.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
