package com.onionloop.catalog.ingredients.leaveningagents

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object LeaveningAgents : Catalog<Ingredient>("LeaveningAgent", "LeaveningAgents", listOf(
    bakingPowder,
    bakingSoda,
))
