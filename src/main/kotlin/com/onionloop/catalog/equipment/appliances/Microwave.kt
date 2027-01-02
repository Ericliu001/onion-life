package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.MicrowaveDefrosting
import com.onionloop.catalog.techniques.MicrowaveReheating
import com.onionloop.catalog.techniques.MicrowaveSteaming
import com.onionloop.model.Appliance

internal val microwave = Appliance(
    name = "Microwave",
    description = "Countertop microwave oven",
    operatingPrinciple = "Microwave energy heats food unevenly as it is absorbed",
    functions = listOf(MicrowaveReheating, MicrowaveDefrosting, MicrowaveSteaming),
    settings = "Power and time",
    temperatureRange = "Power based, no fixed cooking temperature",
    usage = "Use a vented microwave-safe dish and stir between intervals",
    limitations = "Limited browning and uneven heating",
    precautions = "Avoid sealed containers and beware of steam",
    maintenance = "Wipe cavity and wash turntable when cool",
)
