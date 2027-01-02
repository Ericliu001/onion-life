package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Braising
import com.onionloop.catalog.techniques.Stewing
import com.onionloop.model.Appliance

internal val slowCooker = Appliance(
    name = "Slow Cooker",
    description = "Lidded electric crock",
    operatingPrinciple = "Gentle sustained heat cooks moist dishes",
    functions = listOf(Braising, Stewing),
    settings = "Low or high",
    temperatureRange = "Thermostat varies by model",
    usage = "Add thawed ingredients within fill limits and cover",
    limitations = "Slow evaporation",
    precautions = "Lift lid away from face",
    maintenance = "Cool insert before washing",
)
