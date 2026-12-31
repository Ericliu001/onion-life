package com.onionloop.catalog.principles

import com.onionloop.catalog.Catalog
import com.onionloop.model.CulinaryPrinciple

object CulinaryPrinciples : Catalog<CulinaryPrinciple>("CulinaryPrinciple", "CulinaryPrinciples", listOf(
    moistureManagement,
    maillardReaction,
    flavourLayering,
    textureContrast,
    seasoningDistribution,
    flavourBalance,
    aromaPreservation,
    aromaticBlooming,
    flavourConcentration,
    ingredientSequencing,
    surfaceArea,
    emulsification,
    heatManagement,
    residualHeat,
    fondUtilisation,
))
