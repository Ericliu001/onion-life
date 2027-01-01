package com.onionloop.catalog.ingredients.dairy

import com.onionloop.catalog.nutrition.dairy.greekYogurtAsSold
import com.onionloop.model.*

internal val greekYogurt = Ingredient(
    name = "Greek Yogurt",
    aliases = listOf("Greek Yoghurt"),
    category = "Dairy",
    nutritionProfiles = listOf(greekYogurtAsSold),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FERMENTED),
    cookingState = CookingState.NOT_APPLICABLE,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Thick cultured milk",
    flavour = "Tangy",
    aroma = "Lactic",
    texture = "Creamy",
    edibleParts = "Whole product",
    preparation = "Stir until smooth",
    cookingBehaviour = "Can split when boiled",
    typicalQuantity = "100 g per serving",
    selection = "Sealed chilled pack within date",
    storage = "Refrigerate tightly covered",
    precautions = "Contains milk",
    notes = "Temper with warm liquid",
)
