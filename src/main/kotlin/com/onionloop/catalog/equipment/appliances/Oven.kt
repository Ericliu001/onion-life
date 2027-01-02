package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Baking
import com.onionloop.catalog.techniques.Grilling
import com.onionloop.catalog.techniques.Roasting
import com.onionloop.model.Appliance

internal val oven = Appliance(
    name = "Oven",
    description = "Enclosed baking chamber",
    operatingPrinciple = "Elements or gas heat the cavity with optional fan circulation",
    functions = listOf(Baking, Roasting, Grilling),
    settings = "Mode and temperature",
    temperatureRange = "Depends on mode and model",
    usage = "Preheat and centre the dish on a rack",
    limitations = "Fan and conventional settings differ",
    precautions = "Use oven mitts and oven-safe dishes",
    maintenance = "Remove cooled spills and clean racks",
)
