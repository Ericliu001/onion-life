package com.onionloop.catalog.equipment.appliances

import com.onionloop.catalog.techniques.Reheating
import com.onionloop.catalog.techniques.Toasting
import com.onionloop.model.Appliance

internal val toaster = Appliance(
    name = "Toaster",
    description = "Pop-up bread toaster",
    operatingPrinciple = "Radiant elements brown bread surfaces",
    functions = listOf(Toasting, Reheating),
    settings = "Browning dial",
    temperatureRange = "Controlled by browning level",
    usage = "Insert plain bread slices and lower lever",
    limitations = "Slot width limits thickness",
    precautions = "Keep utensils out of slots",
    maintenance = "Unplug and empty cooled crumb tray",
)
