package com.onionloop.catalog.ingredients.spices

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Spices : Catalog<Ingredient>("Spice", "Spices", listOf(
    groundCumin,
    blackPepper,
    paprika,
    chiliFlakes,
    groundCinnamon,
    groundTurmeric,
    curryPowder,
))
