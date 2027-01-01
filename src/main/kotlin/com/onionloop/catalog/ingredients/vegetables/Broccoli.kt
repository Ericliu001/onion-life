package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.model.*

internal val broccoli = Ingredient(
    name = "Broccoli",
    aliases = emptyList(),
    category = "Vegetable",
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Green flower clusters",
    flavour = "Mildly bitter",
    aroma = "Grassy",
    texture = "Firm",
    edibleParts = "Florets and stem",
    preparation = "Wash and divide into even florets",
    cookingBehaviour = "Stems soften more slowly",
    typicalQuantity = "100 g per serving",
    selection = "Tight green buds",
    storage = "Refrigerate dry",
    precautions = "Check inside florets",
    notes = "Peel tough stems",
)
