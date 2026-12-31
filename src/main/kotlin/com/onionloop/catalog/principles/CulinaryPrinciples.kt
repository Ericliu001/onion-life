package com.onionloop.catalog.principles

import com.onionloop.catalog.Catalog
import com.onionloop.model.CulinaryPrinciple

object CulinaryPrinciples : Catalog<CulinaryPrinciple>("CulinaryPrinciple", "CulinaryPrinciples", listOf(
    moistureManagement,
    maillardReaction,
))
