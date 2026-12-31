package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val gram = MeasurementUnit(
    name = "Gram",
    symbol = "g",
    aliases = listOf("grams"),
    dimension = "Mass",
    definition = "1 g = 1 g",
    baseUnit = "g",
    conversionFactor = 1.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
