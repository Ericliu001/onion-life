package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val refrigerateLeftovers = FoodSafetyRule(
    name = "Refrigerate Leftovers",
    category = "Leftovers",
    description = "Keep cooked leftovers cold and eat them soon",
    hazard = "Bacterial growth during chilled storage",
    applicability = "Cooked leftovers other than rice and pasta",
    requirements = listOf(
        "Keep below 5°C and separate from raw food",
        "Eat within 3 days",
    ),
    verification = "Label with the cooking date and check the fridge temperature",
    jurisdiction = "New South Wales, Australia",
    source = "https://www.foodauthority.nsw.gov.au/node/23948",
    lastReviewed = "2027-01-01",
)
