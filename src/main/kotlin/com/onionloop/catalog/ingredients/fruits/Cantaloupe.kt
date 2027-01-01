package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.cantaloupeRaw
import com.onionloop.model.*

internal val cantaloupe = Ingredient(
    name = "Cantaloupe",
    aliases = listOf("Rockmelon"),
    category = "Fruit",
    nutritionProfiles = listOf(cantaloupeRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cantaloupe (loose or packaged)",
    flavour = "Sweet",
    aroma = "Fruity",
    texture = "Moist",
    edibleParts = "Trimmed produce",
    preparation = "Wash and trim as appropriate",
    cookingBehaviour = "Use ripe pieces in fruit salads or spoon over yogurt.",
    typicalQuantity = "100 g as a starting portion",
    selection = "Loose or packaged",
    storage = "Store whole in a cool place and refrigerate once cut",
    precautions = "Check the package for allergens and preparation requirements",
    notes = "Cover cut portions and refrigerate",
)
