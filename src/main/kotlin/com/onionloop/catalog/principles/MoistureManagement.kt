package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val moistureManagement = CulinaryPrinciple(
    name = "Moisture Management",
    category = "Heat transfer",
    description = "Surface water slows browning",
    mechanism = "Evaporation consumes heat",
    conditions = "Wet food or a crowded pan",
    effects = "Steam can soften the surface",
    practicalApplications = listOf("Drain wet surfaces", "Leave room for steam to escape"),
    commonMistakes = listOf("Overcrowding"),
    limitations = "Excess drying can toughen food",
)
