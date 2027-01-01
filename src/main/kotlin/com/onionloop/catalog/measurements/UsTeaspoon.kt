package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val usTeaspoon = MeasurementUnit(
    name = "US Teaspoon",
    symbol = "us-tsp",
    aliases = emptyList(),
    dimension = "Volume",
    definition = "1 us-tsp = 4.92892159375 ml",
    baseUnit = "ml",
    conversionFactor = 4.92892159375,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
