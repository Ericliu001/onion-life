package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Chopping
import com.onionloop.catalog.techniques.Shredding
import com.onionloop.catalog.techniques.Slicing
import com.onionloop.model.Appliance

internal val foodProcessor = Appliance(
    name = "Food Processor",
    description = "Motorised bowl with interchangeable blades",
    operatingPrinciple = "Rotating blade or disc cuts food",
    functions = listOf(Chopping, Slicing, Shredding),
    settings = "Speed and pulse",
    temperatureRange = "No active heating",
    usage = "Fit attachment and lock lid before pulsing",
    limitations = "Small amounts may sit below blade",
    precautions = "Use feed pusher and unplug before changing blades",
    maintenance = "Wash bowl and attachments carefully",
)
