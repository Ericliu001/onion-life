package com.onionloop.catalog.ingredients.sauces

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Sauces : Catalog<Ingredient>("Sauce", "Sauces", listOf(
    soySauce,
    tomatoSauce,
    tomatoPaste,
    mayonnaise,
    mustard,
    oysterSauce,
    fishSauce,
))
