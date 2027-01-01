package com.onionloop.catalog.ingredients.bakeries

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object Bakeries : Catalog<Ingredient>("Bakery", "Bakeries", listOf(
    frozenWaffles,
    frozenGarlicBread,
    bagel,
    pitaBread,
    naan,
    ryeBread,
    wholeWheatBread,
    sourdoughBread,
    englishMuffin,
    burgerBun,
    baguette,
    flatbread,
))
