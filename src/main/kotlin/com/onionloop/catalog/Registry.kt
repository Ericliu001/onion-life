package com.onionloop.catalog

object Registry {
    val catalogs = ingredientCatalogs + listOf(
        com.onionloop.catalog.equipment.cookware.Cookwares,
        com.onionloop.catalog.equipment.tools.KitchenTools,
        com.onionloop.catalog.equipment.appliances.Appliances,
        com.onionloop.catalog.equipment.consumables.Consumables,
        com.onionloop.catalog.techniques.preparation.PreparationMethods,
        com.onionloop.catalog.techniques.cooking.CookingMethods,
        com.onionloop.catalog.techniques.processing.ProcessingMethods,
        com.onionloop.catalog.techniques.finishing.FinishingMethods,
        com.onionloop.catalog.techniques.storage.StorageMethods,
        com.onionloop.catalog.principles.CulinaryPrinciples,
        com.onionloop.catalog.safety.FoodSafetyRules,
        com.onionloop.catalog.nutrition.NutritionProfiles,
        com.onionloop.catalog.measurements.MeasurementUnits,
        com.onionloop.catalog.recipes.Recipes,
    )
    val byKind = catalogs.associateBy { it.kind }
    val byPlural = catalogs.associateBy { it.plural }

    init {
        require(byKind.size == catalogs.size && byPlural.size == catalogs.size)
    }
}
