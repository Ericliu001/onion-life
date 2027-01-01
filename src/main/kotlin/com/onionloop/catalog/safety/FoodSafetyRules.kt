package com.onionloop.catalog.safety

import com.onionloop.catalog.Catalog
import com.onionloop.model.FoodSafetyRule

object FoodSafetyRules : Catalog<FoodSafetyRule>("FoodSafetyRule", "FoodSafetyRules", listOf(
    preventCrossContamination,
    coolLeftoversQuickly,
    refrigerateLeftovers,
    storeCookedRiceAndPasta,
    freezeAndThawLeftovers,
    reheatUntilSteamingHot,
))
