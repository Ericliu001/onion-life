package com.onionloop.model

import java.util.Locale

enum class PackagingType { LOOSE, BAG, BOTTLE, CAN, CARTON, TRAY, PACKET, POUCH, TUB, JAR, BOX, BUNCH }

private val countries = Locale.getISOCountries().toSet()

internal fun marketCode(value: String): String = value.trim().uppercase().also {
    require(it in countries) { "Expected an ISO country code such as AU or US, got '$value'" }
}

/** Quantity per whole pack, or the pricing basis for loose goods. Drained quantity uses the same unit. */
data class PurchaseOption(
    val packaging: PackagingType,
    val quantity: Double,
    val unit: String,
    val markets: Set<String>,
    val drainedQuantity: Double? = null,
) {
    val variableQuantity: Boolean = packaging == PackagingType.LOOSE

    init {
        require(quantity.isFinite() && quantity > 0)
        require(markets.isNotEmpty() && markets.all { it in countries })
        require(unit != "each" || quantity % 1.0 == 0.0)
        require(drainedQuantity == null || (unit in setOf("g", "kg", "oz", "lb") &&
            drainedQuantity > 0 && drainedQuantity <= quantity))
    }
}
