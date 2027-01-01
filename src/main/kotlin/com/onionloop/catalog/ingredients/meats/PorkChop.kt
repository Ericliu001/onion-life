package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.porkChopRaw
import com.onionloop.model.*

internal val porkChop = Ingredient(
    name = "Pork Chop",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(porkChopRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Pork loin portion",
    flavour = "Mild",
    aroma = "Meaty",
    texture = "Firm",
    edibleParts = "Meat",
    preparation = "Pat dry and season",
    cookingBehaviour = "Lean centre dries with prolonged cooking",
    typicalQuantity = "180 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Score the fat edge to reduce curling",
)
