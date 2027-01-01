package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.pumpkinRaw
import com.onionloop.model.*

internal val pumpkin = Ingredient(
    name = "Pumpkin",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(pumpkinRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Hard winter squash",
    flavour = "Sweet",
    aroma = "Nutty",
    texture = "Dense",
    edibleParts = "Flesh",
    preparation = "Peel, deseed and cube",
    cookingBehaviour = "Roasts soft with browned edges",
    typicalQuantity = "150 g per serving",
    selection = "Intact rind",
    storage = "Cool dry place whole, refrigerate cut pieces",
    precautions = "Steady on a flat cut face",
    notes = "Mash for thick soups",
)
