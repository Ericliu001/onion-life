package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.lettuceRaw
import com.onionloop.model.*

internal val lettuce = Ingredient(
    name = "Lettuce",
    aliases = emptyList(),
    category = "Vegetable",
    nutritionProfiles = listOf(lettuceRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Salad greens",
    flavour = "Mild",
    aroma = "Fresh",
    texture = "Crisp",
    edibleParts = "Leaves",
    preparation = "Dry and tear",
    cookingBehaviour = "Wilts quickly",
    typicalQuantity = "50 g per serving",
    selection = "Crisp leaves without slime",
    storage = "Refrigerate dry",
    precautions = "Separate and rinse leaves",
    notes = "Dress just before serving",
)
