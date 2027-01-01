package com.onionloop.catalog.ingredients.mushrooms

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Mushrooms : Catalog<Ingredient>("Mushroom", "Mushrooms", listOf(
    buttonMushroom,
    portobelloMushroom,
    shiitakeMushroom,
    oysterMushroom,
    enokiMushroom,
    creminiMushroom,
    shimejiMushroom,
))
