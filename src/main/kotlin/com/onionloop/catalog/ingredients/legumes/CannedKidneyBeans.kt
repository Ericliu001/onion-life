package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.cannedKidneyBeansDrained
import com.onionloop.model.*

internal val cannedKidneyBeans = Ingredient(
    name = "Canned Kidney Beans",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(cannedKidneyBeansDrained),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cooked red beans",
    flavour = "Earthy",
    aroma = "Mild",
    texture = "Creamy",
    edibleParts = "Beans",
    preparation = "Drain and rinse",
    cookingBehaviour = "Hold shape in stews",
    typicalQuantity = "100 g drained per serving",
    selection = "Undamaged can",
    storage = "Store unopened in pantry and refrigerate opened contents covered",
    precautions = "Use cooked canned beans",
    notes = "Add near the end",
)
