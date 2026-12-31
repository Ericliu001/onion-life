package com.onionloop.catalog.ingredients.eggs

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Eggs : Catalog<Ingredient>("Egg", "Eggs", listOf(
    chickenEgg,
))
