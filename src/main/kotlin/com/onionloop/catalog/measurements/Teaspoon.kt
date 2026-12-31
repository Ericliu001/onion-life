package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val teaspoon = MeasurementUnit(
    name = "Teaspoon",
    symbol = "tsp",
    aliases = listOf("teaspoons"),
    dimension = "Volume",
    definition = "1 tsp = 5 ml",
    baseUnit = "ml",
    conversionFactor = 5.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
