package com.onionloop.catalog.ingredients.plantmilks

import com.onionloop.catalog.nutrition.plantmilks.almondMilkAsSold
import com.onionloop.model.*

internal val almondMilk = Ingredient(
    name = "Almond Milk",
    aliases = emptyList(),
    category = "PlantMilk",
    nutritionProfiles = listOf(almondMilkAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Almond Milk (chilled pack)",
    flavour = "Mild",
    aroma = "Mild",
    texture = "Liquid",
    edibleParts = "Food excluding packaging and any discarded liquid",
    preparation = "Portion while chilled",
    cookingBehaviour = "Check for added sugar before using in a savoury dish.",
    typicalQuantity = "100 ml as a starting amount",
    selection = "Chilled pack",
    storage = "Keep refrigerated",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover and follow the use-by date",
)
