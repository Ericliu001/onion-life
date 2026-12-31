package com.onionloop.catalog.techniques.preparation

import com.onionloop.catalog.Catalog
import com.onionloop.model.Technique

object PreparationMethods : Catalog<Technique>("PreparationMethod", "PreparationMethods", listOf(
    washing,
    slicing,
))
