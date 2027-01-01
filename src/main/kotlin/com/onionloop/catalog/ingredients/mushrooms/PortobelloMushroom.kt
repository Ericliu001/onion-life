package com.onionloop.catalog.ingredients.mushrooms

import com.onionloop.catalog.nutrition.mushrooms.portobelloMushroomRaw
import com.onionloop.model.*

internal val portobelloMushroom = Ingredient(
    name = "Portobello Mushroom",
    aliases = listOf("Flat Mushroom"),
    category = "Mushroom",
    nutritionProfiles = listOf(portobelloMushroomRaw),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Large open cap",
    flavour = "Savoury",
    aroma = "Earthy",
    texture = "Meaty",
    edibleParts = "Cap and tender stem",
    preparation = "Wipe and trim stem",
    cookingBehaviour = "Shrinks as moisture evaporates",
    typicalQuantity = "100 g per serving",
    selection = "Firm dry caps",
    storage = "Refrigerate in paper",
    precautions = "Use cultivated culinary mushrooms",
    notes = "Roast cap down to hold fillings",
)
