package com.onionloop.catalog.ingredients.vegetables

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Vegetables : Catalog<Ingredient>("Vegetable", "Vegetables", listOf(
    carrot,
    broccoli,
))
