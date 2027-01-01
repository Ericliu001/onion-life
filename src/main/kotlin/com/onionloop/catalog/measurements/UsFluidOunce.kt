package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val usFluidOunce = MeasurementUnit(
    name = "US Fluid Ounce",
    symbol = "us-fl-oz",
    aliases = emptyList(),
    dimension = "Volume",
    definition = "1 us-fl-oz = 29.5735295625 ml",
    baseUnit = "ml",
    conversionFactor = 29.5735295625,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
