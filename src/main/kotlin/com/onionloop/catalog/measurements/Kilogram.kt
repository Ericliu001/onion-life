package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val kilogram = MeasurementUnit(
    name = "Kilogram",
    symbol = "kg",
    aliases = listOf("kilograms"),
    dimension = "Mass",
    definition = "1 kg = 1000 g",
    baseUnit = "g",
    conversionFactor = 1000.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
