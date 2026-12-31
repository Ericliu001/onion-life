package com.onionloop.catalog.ingredients.fruits

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Fruits : Catalog<Ingredient>("Fruit", "Fruits", listOf(
    lemon,
    apple,
    banana,
    orange,
    lime,
    avocado,
    strawberry,
    blueberry,
))
