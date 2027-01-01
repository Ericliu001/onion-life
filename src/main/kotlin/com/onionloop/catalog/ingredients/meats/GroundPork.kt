package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.groundPorkRaw
import com.onionloop.model.*

internal val groundPork = Ingredient(
    name = "Ground Pork",
    aliases = listOf("Pork Mince"),
    category = "Meat",
    nutritionProfiles = listOf(groundPorkRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Minced pork",
    flavour = "Mildly sweet",
    aroma = "Meaty",
    texture = "Soft",
    edibleParts = "Meat",
    preparation = "Separate into small clumps",
    cookingBehaviour = "Renders fat as it cooks",
    typicalQuantity = "125 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Mix gently for tender patties",
)
