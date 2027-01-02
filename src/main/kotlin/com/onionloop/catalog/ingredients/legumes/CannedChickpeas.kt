package com.onionloop.catalog.ingredients.legumes

import com.onionloop.catalog.nutrition.legumes.cannedChickpeasDrained
import com.onionloop.model.*

internal val cannedChickpeas = Ingredient(
    name = "Canned Chickpeas",
    aliases = listOf("Tinned Chickpeas", "Canned Garbanzo Beans"),
    category = "Legume",
    nutritionProfiles = listOf(cannedChickpeasDrained),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.CAN, 400.0, "g", setOf("AU"), drainedQuantity = 240.0),
    ),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.CANNED),
    cookingState = CookingState.FULLY_COOKED,
    preparationRequirements = setOf(PreparationRequirement.READY_TO_EAT),
    description = "Cooked pulses in brine",
    flavour = "Nutty",
    aroma = "Earthy",
    texture = "Creamy",
    edibleParts = "Seeds",
    preparation = "Drain and rinse",
    cookingBehaviour = "Can crisp on dry heat",
    typicalQuantity = "120 g drained per serving",
    selection = "Undamaged tin",
    storage = "Refrigerate after opening",
    precautions = "Discard bulging cans",
    notes = "Dry before roasting",
)
