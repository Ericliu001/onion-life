package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.mangoRaw
import com.onionloop.model.*

internal val mango = Ingredient(
    name = "Mango",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(mangoRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Mango (loose or packaged)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Moist",
    edibleParts = "Flesh without stone or skin",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Use ripe pieces in fruit salads or spoon over yogurt.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Loose or packaged",
    storage = "Store whole in a cool place and refrigerate once cut",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
