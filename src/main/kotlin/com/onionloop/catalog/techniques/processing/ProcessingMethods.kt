package com.onionloop.catalog.techniques.processing

import com.onionloop.catalog.Catalog
import com.onionloop.model.Technique

object ProcessingMethods : Catalog<Technique>("ProcessingMethod", "ProcessingMethods", listOf(
    whisking,
    mixing,
))
