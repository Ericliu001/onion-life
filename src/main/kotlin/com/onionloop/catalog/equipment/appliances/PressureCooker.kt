package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Braising
import com.onionloop.catalog.techniques.PressureCooking
import com.onionloop.model.Appliance

internal val pressureCooker = Appliance(
    name = "Pressure Cooker",
    description = "Electric sealed cooker",
    operatingPrinciple = "Trapped steam raises the boiling point",
    functions = listOf(PressureCooking, Braising),
    settings = "Pressure level and time",
    temperatureRange = "Depends on operating pressure",
    usage = "Add required liquid and lock lid according to manual",
    limitations = "Pressurising and release take extra time",
    precautions = "Respect fill limits and never force open under pressure",
    maintenance = "Check seal and clear vent as directed",
)
