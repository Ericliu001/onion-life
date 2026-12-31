package com.onionloop.catalog.ingredients.grains

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Grains : Catalog<Ingredient>("Grain", "Grains", listOf(
    brownRice,
    whiteRice,
    jasmineRice,
    basmatiRice,
    rolledOats,
    pasta,
    spaghetti,
    riceNoodles,
    bread,
    tortilla,
))
