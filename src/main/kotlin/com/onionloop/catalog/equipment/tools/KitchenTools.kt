package com.onionloop.catalog.equipment.tools

import com.onionloop.catalog.Catalog
import com.onionloop.model.KitchenTool

object KitchenTools : Catalog<KitchenTool>("KitchenTool", "KitchenTools", listOf(
    chefsKnife,
    choppingBoard,
    microwaveCover,
    spatula,
    measuringSpoon,
    kitchenScale,
    mixingBowl,
    tongs,
    colander,
    whisk,
    vegetablePeeler,
    grater,
    measuringCup,
    ladle,
    kitchenThermometer,
    storageContainer,
))
