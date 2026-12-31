package com.onionloop.catalog.equipment.cookware

import com.onionloop.catalog.Catalog
import com.onionloop.model.Cookware

object Cookwares : Catalog<Cookware>("Cookware", "Cookwares", listOf(
    fryingPan,
    saucepan,
    stockpot,
    wok,
    bakingTray,
    bakingDish,
    dutchOven,
    microwaveSafeBowl,
    steamerBasket,
))
