package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.cannedBlackBeansAsSold
import com.onionloop.model.*

internal val cannedBlackBeans = Ingredient(
    name = "Canned Black Beans",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(cannedBlackBeansAsSold),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Small cooked dark beans",
    flavour = "Earthy",
    aroma = "Nutty",
    texture = "Soft",
    edibleParts = "Beans",
    preparation = "Drain and rinse",
    cookingBehaviour = "Thicken sauces when mashed",
    typicalQuantity = "100 g drained per serving",
    selection = "Undamaged can",
    storage = "Store unopened in pantry and refrigerate opened contents covered",
    precautions = "Use cooked canned beans",
    notes = "Mash a portion for thicker fillings",
)
