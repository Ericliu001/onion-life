package com.onionloop.catalog.ingredients.seasonings

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Seasonings : Catalog<Ingredient>("Seasoning", "Seasonings", listOf(
    salt,
    garlicPowder,
))
