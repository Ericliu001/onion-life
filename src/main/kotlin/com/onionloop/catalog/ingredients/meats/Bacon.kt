package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.baconRaw
import com.onionloop.model.*

internal val bacon = Ingredient(
    name = "Bacon",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(baconRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Cured pork rashers",
    flavour = "Salty",
    aroma = "Smoky",
    texture = "Chewy",
    edibleParts = "Rashers without rind",
    preparation = "Dice or separate slices",
    cookingBehaviour = "Renders fat and crisps",
    typicalQuantity = "40 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Season other ingredients sparingly",
)
