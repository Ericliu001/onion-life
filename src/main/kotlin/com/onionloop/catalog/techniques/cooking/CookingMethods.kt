package com.onionloop.catalog.techniques.cooking

import com.onionloop.catalog.Catalog
import com.onionloop.model.Technique

object CookingMethods : Catalog<Technique>("CookingMethod", "CookingMethods", listOf(
    panRoasting,
    sauting,
    scrambling,
    stirFrying,
))
