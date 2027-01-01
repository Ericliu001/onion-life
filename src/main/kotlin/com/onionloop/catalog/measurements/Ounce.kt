package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val ounce = MeasurementUnit(
    name = "Ounce",
    symbol = "oz",
    aliases = emptyList(),
    dimension = "Mass",
    definition = "1 oz = 28.349523125 g",
    baseUnit = "g",
    conversionFactor = 28.349523125,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
