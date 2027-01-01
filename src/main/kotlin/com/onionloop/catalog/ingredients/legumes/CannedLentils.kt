package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.cannedLentilsDrained
import com.onionloop.model.*

internal val cannedLentils = Ingredient(
    name = "Canned Lentils",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(cannedLentilsDrained),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cooked lentils",
    flavour = "Earthy",
    aroma = "Nutty",
    texture = "Tender",
    edibleParts = "Seeds",
    preparation = "Drain and rinse gently",
    cookingBehaviour = "Soften further with simmering",
    typicalQuantity = "100 g drained per serving",
    selection = "Undamaged can",
    storage = "Store unopened in pantry and refrigerate opened contents covered",
    precautions = "Use cooked canned beans",
    notes = "Drain well for salads",
)
