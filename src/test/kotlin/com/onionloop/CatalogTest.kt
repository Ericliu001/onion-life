package com.onionloop

import com.onionloop.catalog.Catalog
import com.onionloop.catalog.Registry
import com.onionloop.catalog.ingredients.vegetables.Vegetables
import com.onionloop.cli.command
import kotlin.test.*

class CatalogTest {
    @Test fun allCommandsRoundTrip() {
        assertTrue(command("checkCatalogs").endsWith("OK"))
        assertEquals(Registry.catalogs.size, command("listCatalogs").lines().size)
        for (catalog in Registry.catalogs) {
            assertEquals(catalog.all.map { it.name }, command("list${catalog.plural}").lines())
            for (entry in catalog.all) {
                val task = "show${catalog.kind}"
                val options = mapOf("name" to entry.name)
                assertEquals(entry.toPrompt(), command(task, options))
                for ((key, value) in entry.fields()) {
                    assertEquals(value, command(task, options + ("field" to key)))
                }
            }
        }
    }

    @Test fun selectedFieldsRespectOrder() {
        assertEquals("texture: Crunchy\nname: Carrot", command("showVegetable",
            mapOf("name" to "Carrot", "fields" to "texture, name")))
    }

    @Test fun invalidQueriesFail() {
        for (options in listOf(emptyMap(), mapOf("name" to "Missing"),
            mapOf("name" to "Carrot", "field" to "missing"),
            mapOf("name" to "Carrot", "field" to "name", "fields" to "texture,name"))) {
            assertFailsWith<IllegalArgumentException> { command("showVegetable", options) }
        }
    }

    @Test fun rejectDuplicateAndIncompleteEntries() {
        val carrot = Vegetables["Carrot"]
        assertFailsWith<IllegalArgumentException> { Catalog("Test", "Tests", listOf(carrot, carrot)) }
        assertFailsWith<IllegalArgumentException> { Catalog("Test", "Tests", listOf(carrot.copy(name = ""))) }
    }
}
