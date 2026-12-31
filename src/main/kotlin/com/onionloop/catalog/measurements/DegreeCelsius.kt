package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val degreeCelsius = MeasurementUnit(
    name = "Degree Celsius",
    symbol = "°C",
    aliases = emptyList(),
    dimension = "Temperature",
    definition = "1 °C = 1 °C",
    baseUnit = "°C",
    conversionFactor = 1.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
