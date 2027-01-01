package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val reheatUntilSteamingHot = FoodSafetyRule(
    name = "Reheat Until Steaming Hot",
    category = "Leftovers",
    description = "Heat leftovers thoroughly before eating",
    hazard = "Bacteria surviving in cold spots",
    applicability = "Refrigerated or thawed leftovers eaten hot",
    requirements = listOf(
        "Reheat to at least 60°C and until steaming hot throughout",
        "Stir food heated in a microwave so it heats evenly",
    ),
    verification = "Check the centre of the thickest part with a thermometer",
    jurisdiction = "New South Wales, Australia",
    source = "https://www.foodauthority.nsw.gov.au/node/23948",
    lastReviewed = "2027-01-01",
)
