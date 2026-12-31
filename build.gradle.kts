plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.onionloop"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.snakeyaml:snakeyaml-engine:3.0.1")
    testImplementation(kotlin("test"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}

fun catalogTask(taskName: String, summary: String, vararg optionKeys: String) {
    tasks.register<JavaExec>(taskName) {
        group = "catalog"
        description = summary
        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("com.onionloop.cli.MainKt")
        args(taskName)
        optionKeys.forEach { key ->
            providers.gradleProperty(key).orNull?.let { args("$key=$it") }
        }
    }
}

catalogTask("getInventory", "List compact catalog inventory and preferences.", "profile")
catalogTask("getRecipeContext", "Batch lookup for recipe planning.", "ingredients", "equipment", "methods",
    "principles", "safety", "fields", "profile")
catalogTask("compileRecipe", "Compile and validate recipe YAML.", "file", "out")
catalogTask("listCatalogs", "List catalog commands and reference types.")
catalogTask("checkCatalogs", "Validate catalog entries and command registration.")
catalogTask("checkRecipe", "Validate recipe Markdown at -Pfile.", "file")
file("src/main/resources/catalogs.txt").readLines().forEach { line ->
    val (kind, plural) = line.split(" ")
    catalogTask("list$plural", "List $plural by canonical name.")
    catalogTask("show$kind", "Show $kind by -Pname, optionally -Pfield or -Pfields.", "name", "field", "fields")
}
