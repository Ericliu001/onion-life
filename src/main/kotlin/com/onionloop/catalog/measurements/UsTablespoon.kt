package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val usTablespoon = MeasurementUnit(
    name = "US Tablespoon",
    symbol = "us-tbsp",
    aliases = emptyList(),
    dimension = "Volume",
    definition = "1 us-tbsp = 14.78676478125 ml",
    baseUnit = "ml",
    conversionFactor = 14.78676478125,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
