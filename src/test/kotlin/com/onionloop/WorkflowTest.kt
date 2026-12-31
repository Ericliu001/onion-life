package com.onionloop

import com.onionloop.cli.*
import com.onionloop.recipe.*
import java.io.File
import kotlin.test.*

class WorkflowTest {
    private val example = File("recipes/tomato-egg-rice/recipe.yaml")
    private val options = mapOf("file" to example.path)
    private val profile = mapOf("profile" to "workflows/recipe/preferences.example.yaml")

    @Test fun compactInventoryAndProfile() {
        val inventory = command("getInventory", profile)
        assertContains(inventory, "preferences.cuisines: Chinese, Japanese")
        assertContains(inventory, "Vegetables: [\"Carrot\"")
        assertContains(inventory, "\"Carrot, Raw\"")
        assertFailsWith<IllegalArgumentException> { command("getInventory", mapOf("profile" to "missing.yaml")) }
    }

    @Test fun mixedLookupAndProjections() {
        val request = profile + mapOf("ingredients" to "Egg,Tomato,Rice,Soy Sauce",
            "equipment" to "Frying Pan,Rice Cooker", "methods" to "Scrambling,Stir Frying")
        val response = command("getRecipeContext", request)
        for (expected in listOf("[Egg: Chicken Egg]", "[Grain: White Rice]", "[Appliance: Rice Cooker]",
            "[CookingMethod: Stir Frying]", "precautions:", "substitutions:", "White Rice, Cooked")) {
            assertContains(response, expected)
        }
        val filtered = command("getRecipeContext", request + ("fields" to "preparation,commonMistakes"))
        assertFalse("precautions:" in filtered)
        assertContains(filtered, "commonMistakes:")
        assertContains(command("getRecipeContext", request + ("fields" to "nutrients")), "energyKcal: 143.0")
        assertFailsWith<IllegalArgumentException> { command("getRecipeContext", request + ("fields" to "typo")) }
        assertFailsWith<IllegalArgumentException> { command("getRecipeContext", request + ("methods" to "Egg")) }
    }

    @Test fun exampleRoundTrip() {
        val result = command("compileRecipe", options)
        assertEquals(example.resolveSibling("recipe.md").readText(), result)
        assertContains(result, "Canola Oil] | 9 g |")
        assertContains(result, "Energy (kcal) | 465.21 | 465.21")
        assertContains(result, "Total — 13 minutes")
        assertContains(result, "[Step 2: Scrambled eggs]")
        assertEquals(1, result.substringBefore("## Nutrition").lines().count { "Frying Pan" in it })
    }

    @Test fun servingScalingAndOverlap() {
        val plan = parsePlan(readYaml(example))
        val steps = plan.steps.toMutableList()
        steps[1] = steps[1].copy(start = 0)
        steps[2] = steps[2].copy(start = 4)
        steps[3] = steps[3].copy(start = 9)
        val result = compileRecipe(plan.copy(servings = 2, steps = steps))
        assertContains(result, "Energy (kcal) | 465.21 | 232.61")
        assertContains(result, "Total — 10 minutes")
    }

    @Test fun minimalPlanAndUnitAggregation() {
        val plan = parsePlan(mapOf("name" to "Carrot slices", "servings" to 2,
            "profiles" to mapOf("Carrot" to "Carrot, Raw"),
            "steps" to listOf(mapOf("method" to "Slicing", "minutes" to 2,
                "ingredients" to mapOf("Carrot" to "0.2 kg"), "output" to "Sliced carrots",
                "instructions" to "Slice thinly.", "done" to "Even slices."))))
        val result = compileRecipe(plan)
        assertContains(result, "Carrot] | 200 g")
        assertContains(result, "Energy (kcal) | 69.32 | 34.66")
        val step = plan.steps.single()
        val oil = resolve("ingredients", "Cooking Oil")
        val totals = plan.copy(steps = listOf(step.copy(ingredients = mapOf(oil to "1 tsp")),
            step.copy(ingredients = mapOf(oil to "5 ml")))).shoppingList()
        assertEquals(Total("ml", 10.0), totals[oil])
    }

    @Test fun missingWeightsOrProfilesSuppressTotals() {
        val plan = parsePlan(readYaml(example))
        for (partial in listOf(plan.copy(weights = emptyMap()), plan.copy(profiles = emptyMap()))) {
            val result = compileRecipe(partial)
            assertContains(result, "Totals unavailable")
            assertFalse("Energy (kcal)" in result)
        }
    }

    @Test fun invalidInputCannotOverwriteOutput() {
        val input = File.createTempFile("plan", ".yaml")
        val output = File.createTempFile("result", ".md")
        try {
            output.writeText("original")
            for ((from, to) in listOf(
                "servings: 1" to "servings: 0", "servings: 1" to "servings: 1\nservings: 2",
                "inputs: [2, 3]" to "inputs: [2, 4]", "inputs: [1]" to "inputs: [1]\n    startMinute: 0",
                "Canola Oil: 4 g" to "Canola Oil: 4 ml", "Tomato, Raw" to "Carrot, Raw",
                "Egg: 100 g" to "Egg: 2 each", "minutes: 3" to "minuts: 3",
                "Tomato: 250 g" to "Missing: 250 g", "output: Tomato wedges" to "output: '[invalid]'"
            )) {
                input.writeText(example.readText().replace(from, to))
                assertFailsWith<IllegalArgumentException>(from) {
                    command("compileRecipe", mapOf("file" to input.path, "out" to output.path))
                }
                assertEquals("original", output.readText())
            }
        } finally {
            input.delete()
            output.delete()
        }
    }
}
