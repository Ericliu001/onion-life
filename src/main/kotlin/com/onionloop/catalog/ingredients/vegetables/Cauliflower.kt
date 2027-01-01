package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.cauliflowerRaw
import com.onionloop.model.*

internal val cauliflower = Ingredient(
    name = "Cauliflower",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(cauliflowerRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Pale clustered head",
    flavour = "Mild",
    aroma = "Cabbage-like",
    texture = "Firm",
    edibleParts = "Florets and stem",
    preparation = "Divide and slice stem thinly",
    cookingBehaviour = "Softens and browns when roasted",
    typicalQuantity = "120 g per serving",
    selection = "Compact pale head",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Grate for fine crumbs",
)
