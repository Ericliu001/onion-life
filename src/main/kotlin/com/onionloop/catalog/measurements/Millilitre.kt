package com.onionloop.catalog.measurements

import com.onionloop.model.MeasurementUnit

internal val millilitre = MeasurementUnit(
    name = "Millilitre",
    symbol = "ml",
    aliases = listOf("millilitres"),
    dimension = "Volume",
    definition = "1 ml = 1 ml",
    baseUnit = "ml",
    conversionFactor = 1.0,
    conversionOffset = 0.0,
    region = "Australia",
    notes = "Use within the same dimension.",
)
