package com.onionloop.catalog.ingredients.soups

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Soups : Catalog<Ingredient>("Soup", "Soups", listOf(
    preparedTomatoSoup,
    preparedPumpkinSoup,
    preparedMushroomSoup,
    preparedChickenNoodleSoup,
    preparedVegetableSoup,
    preparedLentilSoup,
    preparedMinestrone,
    instantMisoSoup,
    instantChickenSoup,
    instantTomatoSoup,
))
