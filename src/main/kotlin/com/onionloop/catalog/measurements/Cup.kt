package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val cup = MeasurementUnit(
    name = "Cup",
    symbol = "cup",
    aliases = listOf("cups"),
    dimension = "Volume",
    definition = "1 cup = 250 ml",
    baseUnit = "ml",
    conversionFactor = 250.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
