package com.onionloop.catalog.techniques.storage

import com.onionloop.catalog.Catalog
import com.onionloop.model.Technique

object StorageMethods : Catalog<Technique>("StorageMethod", "StorageMethods", listOf(
    coolingAndPortioning,
    freezing,
    thawing,
))
