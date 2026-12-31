package com.onionloop.catalog.ingredients.liquids

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Liquids : Catalog<Ingredient>("Liquid", "Liquids", listOf(
    water,
    chickenStock,
    vegetableStock,
    coconutMilk,
))
