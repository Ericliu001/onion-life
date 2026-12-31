package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val milligram = MeasurementUnit(
    name = "Milligram",
    symbol = "mg",
    aliases = listOf("milligrams"),
    dimension = "Mass",
    definition = "1 mg = 0.001 g",
    baseUnit = "g",
    conversionFactor = 0.001,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
