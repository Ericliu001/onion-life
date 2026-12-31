package com.onionloop

import com.onionloop.cli.checkRecipe
import com.onionloop.cli.command
import java.io.File
import kotlin.test.*

class RecipeTest {
    private val file = File("recipes/cumin-carrots/recipe.md")
    private val example = file.readText()

    @Test fun templateMatchesChecker() {
        val template = File("workflows/recipe/template.md").readText()
        checkRecipe(template.substringAfter("```markdown").substringBefore("```"))
    }

    @Test fun completeRecipe() {
        assertTrue(command("checkRecipe", mapOf("file" to file.path)).startsWith("Recipe OK"))
    }

    @Test fun quantitiesUseCommonBaseAndSum() {
        checkRecipe(example.replace("— 300 g", "— 0.3 kg")
            .replace("— 15 ml", "— 2 tsp\n- [CookingFat: Olive Oil] — 5 ml")
            .replace("— ¼ tsp", "— 1/4 tsp"))
    }

    @Test fun rejectBrokenRecipes() {
        val changes = listOf(
            "Vegetable: Carrot" to "Vegetable: Missing",
            "Spice: Ground Cumin" to "Vegetable: Ground Cumin",
            "— 300 g" to "— 299 g",
            "— 300 g" to "— 300 garbage",
            "- [CookingMethod: Pan Roasting]" to "",
            "- [KitchenTool: Kitchen Scale]" to "- Kitchen Scale",
            "#### Inputs" to "#### Ingredients",
            "— 300 g" to "— 300 ml",
            "— 300 g" to "— 1/0 g",
            "Step 1: Sliced carrots" to "Step 2: Browned carrots",
            "Step 1: Sliced carrots" to "Step 1: Diced carrots",
            "### Step 2" to "### Step 4",
            "#### Instructions" to "#### Missing",
            "- [KitchenTool: Spatula]" to "",
            "- [Spice: Ground Cumin] — 1 tsp" to "",
            "[CookingMethod: Sautéing]" to "[CookingMethod:Sautéing]"
        )
        for ((from, to) in changes) {
            assertFailsWith<IllegalArgumentException>(from) { checkRecipe(example.replaceFirst(from, to)) }
        }
    }
}
