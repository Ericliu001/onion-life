package com.onionloop.catalog.equipment.appliances

import com.onionloop.model.Appliance

internal val stovetop = Appliance(
    name = "Stovetop",
    description = "Adjustable hob",
    operatingPrinciple = "Transfers energy to the pan",
    functions = listOf("Heat", "Simmer"),
    settings = "Low to high",
    temperatureRange = "Varies by model and load",
    usage = "Centre pan over a matching zone",
    limitations = "Settings vary between models",
    precautions = "Residual heat can burn",
    maintenance = "Clean when cool",
)
