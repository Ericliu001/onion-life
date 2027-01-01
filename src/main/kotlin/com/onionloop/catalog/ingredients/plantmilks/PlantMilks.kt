package com.onionloop.catalog.ingredients.plantmilks

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object PlantMilks : Catalog<Ingredient>("PlantMilk", "PlantMilks", listOf(
    soyMilk,
    oatMilk,
    almondMilk,
))
