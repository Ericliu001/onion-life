package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val emulsification = CulinaryPrinciple(
    name = "Emulsification", category = "Cooking technique",
    description = "Disperse oil in water",
    mechanism = "Agitation breaks oil into small droplets",
    conditions = "Dressing contains oil and water",
    effects = "Even coating",
    practicalApplications = listOf("Whisk oil gradually into a dressing with an emulsifier to help it cling."),
    commonMistakes = listOf("Adding oil too quickly"),
    limitations = "Emulsions may separate",
)
