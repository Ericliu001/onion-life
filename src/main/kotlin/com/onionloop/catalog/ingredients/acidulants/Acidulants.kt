package com.onionloop.catalog.ingredients.acidulants

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Acidulants : Catalog<Ingredient>("Acidulant", "Acidulants", listOf(
    riceVinegar,
    whiteVinegar,
    appleCiderVinegar,
))
