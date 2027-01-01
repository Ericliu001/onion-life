package com.onionloop.catalog.ingredients.pastries

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Pastries : Catalog<Ingredient>("Pastry", "Pastries", listOf(
    frozenPuffPastry,
    frozenShortcrustPastry,
))
