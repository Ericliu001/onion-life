package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.Catalog
import com.onionloop.model.Appliance

object Appliances : Catalog<Appliance>("Appliance", "Appliances", listOf(
    stovetop,
    microwave,
    airFryer,
    riceCooker,
    oven,
    electricKettle,
    toaster,
    blender,
    foodProcessor,
    slowCooker,
    pressureCooker,
))
