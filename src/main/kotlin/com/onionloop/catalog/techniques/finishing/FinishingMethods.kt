package com.onionloop.catalog.techniques.finishing

import com.onionloop.catalog.Catalog
import com.onionloop.model.Technique

object FinishingMethods : Catalog<Technique>("FinishingMethod", "FinishingMethods", listOf(
    plating,
))
