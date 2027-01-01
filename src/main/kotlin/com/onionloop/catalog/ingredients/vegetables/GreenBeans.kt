package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.greenBeansRaw
import com.onionloop.model.*

internal val greenBeans = Ingredient(
    name = "Green Beans",
    aliases = listOf("String Beans"),
    category = "Vegetable",
    nutritionProfiles = listOf(greenBeansRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Slender pods",
    flavour = "Sweet",
    aroma = "Grassy",
    texture = "Snappy",
    edibleParts = "Pods",
    preparation = "Trim ends and cook",
    cookingBehaviour = "Soften with prolonged simmering",
    typicalQuantity = "80 g per serving",
    selection = "Firm with no soft spots",
    storage = "Refrigerate in the crisper",
    precautions = "Wash before cutting",
    notes = "Cut to equal lengths",
)
