package com.onionloop.catalog.techniques.cooking

import com.onionloop.catalog.Catalog
import com.onionloop.catalog.techniques.*
import com.onionloop.model.Technique

object CookingMethods : Catalog<Technique>("CookingMethod", "CookingMethods", listOf(
    AirFrying,
    MicrowaveSteaming,
    MicrowaveReheating,
    PanRoasting,
    Sauteing,
    Scrambling,
    StirFrying,
    Simmering,
    Boiling,
    Baking,
    RiceCooking,
    Toasting,
    Roasting,
    Crisping,
    Reheating,
    Grilling,
    BoilingWater,
    KeepingWarm,
    Braising,
    Stewing,
    PressureCooking,
    Heating,
))
