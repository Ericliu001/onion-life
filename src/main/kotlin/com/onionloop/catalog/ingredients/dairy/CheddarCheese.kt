package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.cheddarCheeseAsSold
import com.onionloop.model.*

internal val cheddarCheese = Ingredient(
    name = "Cheddar Cheese",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(cheddarCheeseAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Firm aged cheese",
    flavour = "Sharp",
    aroma = "Savoury",
    texture = "Dense",
    edibleParts = "Cheese",
    preparation = "Grate or slice",
    cookingBehaviour = "Melts and may separate over high heat",
    typicalQuantity = "30 g per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Grate finely for sauces",
)
