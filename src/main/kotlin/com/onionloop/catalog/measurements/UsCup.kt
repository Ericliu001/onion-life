package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val usCup = MeasurementUnit(
    name = "US Cup",
    symbol = "us-cup",
    aliases = emptyList(),
    dimension = "Volume",
    definition = "1 us-cup = 236.5882365 ml",
    baseUnit = "ml",
    conversionFactor = 236.5882365,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
