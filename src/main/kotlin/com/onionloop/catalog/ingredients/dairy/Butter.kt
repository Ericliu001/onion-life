package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.butterAsSold
import com.onionloop.model.*

internal val butter = Ingredient(
    name = "Butter",
    aliases = emptyList(),
    category = "Dairy",
    nutritionProfiles = listOf(butterAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Churned milk fat",
    flavour = "Rich",
    aroma = "Creamy",
    texture = "Firm",
    edibleParts = "Whole product",
    preparation = "Cube or soften",
    cookingBehaviour = "Milk solids brown then burn",
    typicalQuantity = "10 g per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Use unsalted for seasoning control",
)
