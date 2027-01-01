package com.onionloop.catalog.ingredients.sweeteners

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Sweeteners : Catalog<Ingredient>("Sweetener", "Sweeteners", listOf(
    sugar,
    brownSugar,
    honey,
    mapleSyrup,
))
