package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val litre = MeasurementUnit(
    name = "Litre",
    symbol = "L",
    aliases = listOf("litres"),
    dimension = "Volume",
    definition = "1 L = 1000 ml",
    baseUnit = "ml",
    conversionFactor = 1000.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
