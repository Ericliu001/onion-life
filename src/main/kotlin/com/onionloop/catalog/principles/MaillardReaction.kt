package com.onionloop.catalog.principles

import com.onionloop.model.CulinaryPrinciple

internal val maillardReaction = CulinaryPrinciple(
    name = "Maillard Reaction",
    category = "Browning",
    description = "Amino compounds react with reducing sugars",
    mechanism = "Heat accelerates formation of flavour and colour compounds",
    conditions = "Favoured by hot relatively dry surfaces",
    effects = "Roasted aromas and brown colour",
    practicalApplications = listOf("Brown in small batches"),
    commonMistakes = listOf("Confusing browning with burning"),
    limitations = "Colour alone cannot verify food safety",
)
