package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.nutrition.mayonnaiseRegular
import com.onionloop.model.*

internal val mayonnaise = Ingredient(
    name = "Mayonnaise",
    aliases = emptyList(),
    category = "Sauce",
    nutritionProfiles = listOf(mayonnaiseRegular),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Emulsified dressing",
    flavour = "Tangy",
    aroma = "Mild",
    texture = "Creamy",
    edibleParts = "Dressing",
    preparation = "Spoon into cold mixtures",
    cookingBehaviour = "May split when heated",
    typicalQuantity = "15 g per serving",
    selection = "Sealed bottle or jar",
    storage = "Follow label after opening",
    precautions = "Check label for allergens",
    notes = "Thin with lemon juice",
)
