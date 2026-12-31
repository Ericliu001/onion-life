package com.onionloop.catalog.nutrition

import com.onionloop.catalog.Catalog
import com.onionloop.model.Nutrition

object NutritionProfiles : Catalog<Nutrition>("NutritionProfile", "NutritionProfiles", listOf(
    carrotRaw,
    tomatoRaw,
    chickenEggRaw,
    whiteRiceCooked,
    canolaOilPlain,
    soySauceShoyu,
    cucumberRaw,
    springOnionRaw,
    peasFrozen,
    tunaDrained,
    mayonnaiseRegular,
))
