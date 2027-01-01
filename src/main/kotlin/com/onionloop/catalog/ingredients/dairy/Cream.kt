package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.creamAsSold
import com.onionloop.model.*

internal val cream = Ingredient(
    name = "Cream",
    aliases = listOf("Heavy Cream", "Pouring Cream"),
    category = "Dairy",
    nutritionProfiles = listOf(creamAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Liquid dairy fat emulsion",
    flavour = "Rich",
    aroma = "Milky",
    texture = "Smooth",
    edibleParts = "Whole product",
    preparation = "Measure chilled",
    cookingBehaviour = "Thickens as it reduces",
    typicalQuantity = "30 ml per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Choose whipping cream for aeration",
)
