package com.onionloop.catalog.ingredients.herbs

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Herbs : Catalog<Ingredient>("Herb", "Herbs", listOf(
    coriander,
    parsley,
    basil,
    mint,
    rosemary,
    dill,
    chives,
    freshOregano,
))
