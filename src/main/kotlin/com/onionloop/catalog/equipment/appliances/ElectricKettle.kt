package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.BoilingWater
import com.onionloop.model.Appliance

internal val electricKettle = Appliance(
    name = "Electric Kettle",
    description = "Water boiler",
    operatingPrinciple = "Electric element heats water to automatic shutoff",
    functions = listOf(BoilingWater),
    settings = "On or temperature preset",
    temperatureRange = "Up to local boiling point",
    usage = "Fill between level marks and close lid",
    limitations = "Designed for water only",
    precautions = "Keep hands clear of steam",
    maintenance = "Descale as directed",
)
