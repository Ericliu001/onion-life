package com.onionloop.catalog.nutrition

import com.onionloop.catalog.Catalog
import com.onionloop.catalog.ingredientCatalogs
import com.onionloop.model.Nutrition

object NutritionProfiles : Catalog<Nutrition>(
    "NutritionProfile", "NutritionProfiles",
    ingredientCatalogs.flatMap { catalog -> catalog.all.flatMap { it.nutritionProfiles } },
)
