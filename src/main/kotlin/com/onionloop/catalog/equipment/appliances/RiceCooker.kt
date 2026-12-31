package com.onionloop.catalog.equipment.appliances

import com.onionloop.model.Appliance

internal val riceCooker = Appliance(
    name = "Rice Cooker",
    description = "Electric cooker with removable bowl",
    operatingPrinciple = "A heating element warms the bowl and a sensor controls the cycle",
    functions = listOf("Cook rice", "Keep warm"),
    settings = "Rice program or cook switch",
    temperatureRange = "Automatic cycle varies by model",
    usage = "Match the supplied rice cup to bowl markings and select the grain program",
    limitations = "Water requirements depend on grain and model",
    precautions = "Keep clear of the steam outlet",
    maintenance = "Wash inner pot and clean vent as directed",
)
