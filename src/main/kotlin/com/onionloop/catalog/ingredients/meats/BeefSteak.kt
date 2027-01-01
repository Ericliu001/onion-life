package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.beefSteakRaw
import com.onionloop.model.*

internal val beefSteak = Ingredient(
    name = "Beef Steak",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(beefSteakRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Whole beef cut",
    flavour = "Rich",
    aroma = "Beefy",
    texture = "Firm",
    edibleParts = "Muscle",
    preparation = "Pat dry before searing",
    cookingBehaviour = "Browns on a hot surface",
    typicalQuantity = "180 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Slice across the grain",
)
