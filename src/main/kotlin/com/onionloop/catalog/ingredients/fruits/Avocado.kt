package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.nutrition.fruits.avocadoRaw
import com.onionloop.model.*

internal val avocado = Ingredient(
    name = "Avocado",
    aliases = emptyList(),
    category = "Fruit",
    nutritionProfiles = listOf(avocadoRaw),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Large stone fruit",
    flavour = "Mild",
    aroma = "Nutty",
    texture = "Buttery",
    edibleParts = "Flesh",
    preparation = "Halve and spoon out stone",
    cookingBehaviour = "Softens further when warm",
    typicalQuantity = "70 g per serving",
    selection = "Yields slightly to pressure",
    storage = "Refrigerate when ripe",
    precautions = "Wash before cutting",
    notes = "Mash with citrus to slow browning",
)
