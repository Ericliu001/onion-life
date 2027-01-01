package com.onionloop.catalog.ingredients.meats

import com.onionloop.catalog.nutrition.meats.groundChickenRaw
import com.onionloop.model.*

internal val groundChicken = Ingredient(
    name = "Ground Chicken",
    aliases = listOf("Chicken Mince"),
    category = "Meat",
    nutritionProfiles = listOf(groundChickenRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Ground Chicken (loose or packaged)",
    flavour = "Savoury",
    aroma = "Meaty",
    texture = "Moist",
    edibleParts = "Edible meat without bones or shells",
    preparation = "Portion before cooking",
    cookingBehaviour = "Brown in batches and break into small crumbles for a filling.",
    typicalQuantity = "120 g as a main",
    selection = "Loose or packaged",
    storage = "Keep refrigerated",
    precautions = "Keep raw juices away from ready-to-eat food and verify doneness",
    notes = "Cover cut portions and refrigerate",
)
