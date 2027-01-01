package com.onionloop.catalog.recipes

import com.onionloop.catalog.Catalog
import com.onionloop.model.Recipe

object Recipes : Catalog<Recipe>("Recipe", "Recipes", listOf(
    airFryerTofuAndBroccoli,
    crispyPeanutTofuRice,
    cuminCarrots,
    gingerSesameTofuWithBokChoy,
    paprikaChickpeasWithGarlicSpinach,
    soyButterMushroomEggRice,
    tomatoEggRice,
    tunaMayoCucumberRice,
    redLentilTomatoCurry,
    blackBeanCornChilli,
    batchCookedRice,
))
