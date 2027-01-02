package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Crisping
import com.onionloop.catalog.techniques.Reheating
import com.onionloop.catalog.techniques.Roasting
import com.onionloop.model.Appliance

internal val airFryer = Appliance(
    name = "Air Fryer",
    description = "Compact convection cooker",
    operatingPrinciple = "A fan circulates hot air around a perforated basket",
    functions = listOf(Roasting, Crisping, Reheating),
    settings = "Temperature and timer",
    temperatureRange = "Model dependent",
    usage = "Arrange food loosely and turn partway through",
    limitations = "Crowding reduces crispness",
    precautions = "Keep vents clear and avoid loose liners",
    maintenance = "Wash cooled basket and remove grease",
)
