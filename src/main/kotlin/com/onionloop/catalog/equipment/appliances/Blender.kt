package com.onionloop.catalog.equipment.appliances

import com.onionloop.model.Appliance

internal val blender = Appliance(
    name = "Blender",
    description = "Motorised jug with blades",
    operatingPrinciple = "Rotating blades shear ingredients in liquid",
    functions = listOf("Blend", "Puree", "Emulsify"),
    settings = "Speed and pulse",
    temperatureRange = "No active heating on standard models",
    usage = "Add liquid first and secure lid before starting low",
    limitations = "Thick mixtures may stall",
    precautions = "Avoid hot liquids unless rated for them",
    maintenance = "Unplug before cleaning blades",
)
