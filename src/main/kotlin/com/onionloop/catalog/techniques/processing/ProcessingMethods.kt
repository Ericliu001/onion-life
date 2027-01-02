package com.onionloop.catalog.techniques.processing

import com.onionloop.catalog.Catalog
import com.onionloop.catalog.techniques.*
import com.onionloop.model.Technique

object ProcessingMethods : Catalog<Technique>("ProcessingMethod", "ProcessingMethods", listOf(
    Whisking,
    Mixing,
    Blending,
    Pureeing,
    Emulsifying,
))
