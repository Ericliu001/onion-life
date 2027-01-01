package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.nutrition.vegetables.bokChoyRaw
import com.onionloop.model.*

internal val bokChoy = Ingredient(
    name = "Bok Choy",
    aliases = listOf("Pak Choi"),
    category = "Vegetable",
    nutritionProfiles = listOf(bokChoyRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Leafy brassica",
    flavour = "Mild",
    aroma = "Green",
    texture = "Crunchy ribs",
    edibleParts = "Leaves and stems",
    preparation = "Split stalks from leaves",
    cookingBehaviour = "Stems need longer",
    typicalQuantity = "100 g per serving",
    selection = "Crisp leaves without slime",
    storage = "Refrigerate dry",
    precautions = "Separate and rinse leaves",
    notes = "Add leaves last",
)
