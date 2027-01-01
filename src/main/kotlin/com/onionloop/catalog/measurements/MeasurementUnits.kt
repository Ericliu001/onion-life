package com.onionloop.catalog.measurements

import com.onionloop.catalog.Catalog
import com.onionloop.model.MeasurementUnit

object MeasurementUnits : Catalog<MeasurementUnit>("MeasurementUnit", "MeasurementUnits", listOf(
    gram,
    kilogram,
    milligram,
    millilitre,
    litre,
    teaspoon,
    tablespoon,
    cup,
    usCup,
    usTablespoon,
    usTeaspoon,
    ounce,
    pound,
    usFluidOunce,
    degreeCelsius,
))
