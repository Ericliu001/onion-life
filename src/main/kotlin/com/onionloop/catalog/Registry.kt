package com.onionloop.catalog

object Registry {
    val catalogs = listOf(
        com.onionloop.catalog.ingredients.vegetables.Vegetables,
        com.onionloop.catalog.ingredients.fruits.Fruits,
        com.onionloop.catalog.ingredients.meats.Meats,
        com.onionloop.catalog.ingredients.seafood.Seafood,
        com.onionloop.catalog.ingredients.eggs.Eggs,
        com.onionloop.catalog.ingredients.dairy.Dairy,
        com.onionloop.catalog.ingredients.grains.Grains,
        com.onionloop.catalog.ingredients.legumes.Legumes,
        com.onionloop.catalog.ingredients.mushrooms.Mushrooms,
        com.onionloop.catalog.ingredients.nutsandseeds.NutsAndSeeds,
        com.onionloop.catalog.ingredients.herbs.Herbs,
        com.onionloop.catalog.ingredients.spices.Spices,
        com.onionloop.catalog.ingredients.seasonings.Seasonings,
        com.onionloop.catalog.ingredients.sauces.Sauces,
        com.onionloop.catalog.ingredients.cookingfats.CookingFats,
        com.onionloop.catalog.ingredients.sweeteners.Sweeteners,
        com.onionloop.catalog.ingredients.acidulants.Acidulants,
        com.onionloop.catalog.ingredients.liquids.Liquids,
        com.onionloop.catalog.ingredients.floursandstarches.FloursAndStarches,
        com.onionloop.catalog.ingredients.leaveningagents.LeaveningAgents,
        com.onionloop.catalog.ingredients.preparedfoods.PreparedFoods,
        com.onionloop.catalog.ingredients.preparedmeals.PreparedMeals,
        com.onionloop.catalog.ingredients.pastries.Pastries,
        com.onionloop.catalog.ingredients.bakeries.Bakeries,
        com.onionloop.catalog.ingredients.soups.Soups,
        com.onionloop.catalog.ingredients.plantmilks.PlantMilks,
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
