package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.parmesanAsSold
import com.onionloop.model.*

internal val parmesan = Ingredient(
    name = "Parmesan",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(parmesanAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Hard aged cheese",
    flavour = "Salty",
    aroma = "Nutty",
    texture = "Granular",
    edibleParts = "Cheese",
    preparation = "Grate finely",
    cookingBehaviour = "Melts into warm sauces",
    typicalQuantity = "10 g per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Add off heat while stirring",
)
