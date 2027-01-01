package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.sausageRaw
import com.onionloop.model.*

internal val sausage = Ingredient(
    name = "Sausage",
    aliases = emptyList(),
    category = "Meat",
    nutritionProfiles = listOf(sausageRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.PREPARED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Seasoned meat in casing",
    flavour = "Savoury",
    aroma = "Spiced",
    texture = "Springy",
    edibleParts = "Filling and edible casing",
    preparation = "Separate links",
    cookingBehaviour = "Casing browns before centre cooks",
    typicalQuantity = "100 g per serving",
    selection = "Intact chilled pack within use-by date",
    storage = "Refrigerate sealed on the bottom shelf",
    precautions = "Keep raw juices away from ready-to-eat food and check doneness with a thermometer",
    notes = "Turn regularly over moderate heat",
)
