package com.onionloop.catalog.equipment.tools

import com.onionloop.model.KitchenTool

internal val kitchenThermometer = KitchenTool(
    name = "Kitchen Thermometer",
    category = "Measurement",
    description = "Digital probe",
    purpose = "Check internal temperature",
    usage = "Insert into thickest part away from bone",
    limitations = "Reading depends on probe placement",
    precautions = "Check rating before leaving in oven",
    maintenance = "Clean probe between uses",
)
