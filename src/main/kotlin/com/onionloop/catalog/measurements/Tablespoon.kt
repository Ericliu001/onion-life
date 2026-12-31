package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val tablespoon = MeasurementUnit(
    name = "Tablespoon",
    symbol = "tbsp",
    aliases = listOf("tablespoons"),
    dimension = "Volume",
    definition = "1 tbsp = 20 ml",
    baseUnit = "ml",
    conversionFactor = 20.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
