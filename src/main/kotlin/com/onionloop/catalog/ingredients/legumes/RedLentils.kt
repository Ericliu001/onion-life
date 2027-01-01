package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.redLentilsDry
import com.onionloop.model.*

internal val redLentils = Ingredient(
    name = "Red Lentils",
    aliases = emptyList(),
    category = "Legume",
    nutritionProfiles = listOf(redLentilsDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Dry split lentils",
    flavour = "Mild",
    aroma = "Earthy",
    texture = "Firm",
    edibleParts = "Seeds",
    preparation = "Sort and rinse",
    cookingBehaviour = "Collapse into a thick puree",
    typicalQuantity = "60 g dry per serving",
    selection = "Clean dry grains",
    storage = "Keep dry and sealed",
    precautions = "Cook according to pack directions",
    notes = "Stir as the mixture thickens",
)
