package com.onionloop.catalog

import com.onionloop.model.Ingredient

// Shared by Registry and the derived nutrition catalog to avoid circular initialization.
internal val ingredientCatalogs: List<Catalog<Ingredient>> = listOf(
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
)
