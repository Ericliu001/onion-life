package com.onionloop.catalog.ingredients.mushrooms

import com.onionloop.catalog.nutrition.mushrooms.buttonMushroomRaw
import com.onionloop.model.*

internal val buttonMushroom = Ingredient(
    name = "Button Mushroom",
    aliases = emptyList(),
    category = "Mushroom",
    nutritionProfiles = listOf(buttonMushroomRaw),
    purchaseOptions = listOf(
        PurchaseOption(PackagingType.TRAY, 200.0, "g", setOf("AU")),
        PurchaseOption(PackagingType.TRAY, 8.0, "oz", setOf("US")),
    ),
    storageType = StorageType.REFRIGERATED,
    processing = setOf(ProcessingType.FRESH),
    cookingState = CookingState.RAW,
    preparationRequirements = setOf(PreparationRequirement.COOK_BEFORE_EATING),
    description = "Cultivated white mushroom",
    flavour = "Umami",
    aroma = "Earthy",
    texture = "Springy",
    edibleParts = "Cap and stem",
    preparation = "Wipe clean and slice",
    cookingBehaviour = "Releases water before browning",
    typicalQuantity = "100 g per serving",
    selection = "Firm dry caps",
    storage = "Refrigerate in paper",
    precautions = "Use identified edible mushrooms",
    notes = "Avoid crowding",
)
