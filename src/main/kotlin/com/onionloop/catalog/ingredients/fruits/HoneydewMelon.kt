package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.honeydewMelonRaw
import com.onionloop.model.*

internal val honeydewMelon = Ingredient(
    name = "Honeydew Melon",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(honeydewMelonRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Honeydew Melon (loose or packaged)",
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
