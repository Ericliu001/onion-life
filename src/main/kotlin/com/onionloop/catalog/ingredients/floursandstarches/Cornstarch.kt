package com.onionloop.catalog.ingredients.floursandstarches

import com.onionloop.catalog.nutrition.floursandstarches.cornstarchDry
import com.onionloop.model.*

internal val cornstarch = Ingredient(
    name = "Cornstarch",
    aliases = listOf("Cornflour (Maize)", "Maize Starch"),
    category = "FlourAndStarch",
    nutritionProfiles = listOf(cornstarchDry),
    storageType = StorageType.AMBIENT,
    processing = setOf(ProcessingType.DRIED),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.FOLLOW_PACKAGE),
    description = "Maize starch",
    flavour = "Neutral",
    aroma = "Neutral",
    texture = "Powdery",
    edibleParts = "Starch",
    preparation = "Disperse in cold water",
    cookingBehaviour = "Thickens when heated in liquid",
    typicalQuantity = "1 tsp per 100 ml",
    selection = "Fine powder",
    storage = "Store dry",
    precautions = "Avoid adding dry to hot liquid",
    notes = "Stir slurry before using",
)
