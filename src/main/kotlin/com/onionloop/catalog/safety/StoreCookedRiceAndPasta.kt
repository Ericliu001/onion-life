package com.onionloop.catalog.safety

import com.onionloop.model.FoodSafetyRule

internal val storeCookedRiceAndPasta = FoodSafetyRule(
    name = "Store Cooked Rice and Pasta",
    category = "Leftovers",
    description = "Use a shorter limit for cooked rice and pasta",
    hazard = "Bacillus cereus spores can survive cooking and grow as food cools",
    applicability = "Cooked rice or pasta, alone or mixed into a dish",
    requirements = listOf(
        "Refrigerate or freeze within 2 hours",
        "Eat refrigerated portions within 2 days",
        "Reheat only once",
    ),
    verification = "Label with the cooking date and reheat one portion at a time",
    jurisdiction = "New South Wales, Australia",
    source = "https://www.foodauthority.nsw.gov.au/node/23948",
    lastReviewed = "2027-01-01",
)
