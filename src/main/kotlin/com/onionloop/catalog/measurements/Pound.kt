package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val pound = MeasurementUnit(
    name = "Pound",
    symbol = "lb",
    aliases = emptyList(),
    dimension = "Mass",
    definition = "1 lb = 453.59237 g",
    baseUnit = "g",
    conversionFactor = 453.59237,
    conversionOffset = 0.0,
    region = "United States",
    notes = "US customary measure.",
)
