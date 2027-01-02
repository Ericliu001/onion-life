package com.onionloop.catalog.techniques.finishing

import com.onionloop.catalog.Catalog
import com.onionloop.catalog.techniques.*
import com.onionloop.model.Technique

object FinishingMethods : Catalog<Technique>("FinishingMethod", "FinishingMethods", listOf(
    Plating,
))
