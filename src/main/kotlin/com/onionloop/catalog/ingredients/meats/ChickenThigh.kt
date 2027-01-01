package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.chickenThighRaw
import com.onionloop.model.*

internal val chickenThigh = Ingredient(
    name = "Chicken Thigh",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(chickenThighRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Boneless dark poultry meat",
    flavour = "Rich",
    aroma = "Savoury",
    texture = "Juicy",
    edibleParts = "Muscle",
    preparation = "Trim excess fat and portion",
    cookingBehaviour = "Stays moist during braising",
    typicalQuantity = "150 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Unfold for even thickness",
)
