package com.onionloop.catalog.ingredients.preparedmeals

import com.onionloop.catalog.Catalog
import com.onionloop.model.Ingredient

object PreparedMeals : Catalog<Ingredient>("PreparedMeal", "PreparedMeals", listOf(
    frozenLasagna,
    frozenCheeseLasagna,
    frozenSpaghettiBolognese,
    frozenFriedRice,
    frozenChickenCurry,
    frozenMacaroniandCheese,
    frozenPizza,
    frozenCheesePizza,
    frozenPepperoniPizza,
    frozenBurrito,
))
