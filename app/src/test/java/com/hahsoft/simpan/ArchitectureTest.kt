package com.hahsoft.simpan

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ArchitectureTest {
    @Test
    fun scansProjectSources() {
        assertTrue(sourceFiles().size > 50)
        assertTrue(gradleFiles().size >= 8)
    }

    @Test
    fun rawColorsOnlyInDesignSystemTokenLayer() {
        val violations =
            sourceFiles()
                .filter {
                    !it.path.contains(
                        "/core/designsystem/src/main/java/com/hahsoft/simpan/core/designsystem/token/",
                    )
                }.filter { Regex("Color\\(0x[0-9a-fA-F]+").containsMatchIn(it.readText()) }
                .map { it.relativePath() }

        assertTrue("Raw color literals: $violations", violations.isEmpty())
    }

    @Test
    fun featuresAndAppDoNotUseRawDpOrSp() {
        val violations =
            sourceFiles()
                .filter { it.path.contains("/feature/") || it.path.contains("/app/src/main/") }
                .filter { Regex("""(\d+(\.\d+)?)\.(dp|sp)\b""").containsMatchIn(it.readText()) }
                .map { it.relativePath() }

        assertTrue("Raw dp/sp values: $violations", violations.isEmpty())
    }

    @Test
    fun navigation2IsForbidden() {
        val forbidden = listOf("androidx.navigation.compose", "NavController", "NavHost", "NavType")
        val violations =
            sourceFiles()
                .flatMap { file -> forbidden.filter { it in file.readText() }.map { "${file.relativePath()}:$it" } }

        assertTrue("Navigation 2 usages: $violations", violations.isEmpty())
    }

    @Test
    fun hiltDaggerAndKaptAreForbidden() {
        val forbidden = listOf("dagger.hilt", "@HiltViewModel", "@AndroidEntryPoint", "@Inject")
        val violations =
            sourceFiles()
                .flatMap { file -> forbidden.filter { it in file.readText() }.map { "${file.relativePath()}:$it" } }
        val gradleViolations =
            gradleFiles()
                .filter { Regex("\\bkapt\\b|dagger|hilt").containsMatchIn(it.readText()) }
                .map { it.relativePath() }

        assertTrue("Hilt/Dagger usages: $violations", violations.isEmpty())
        assertTrue("Hilt/Dagger Gradle config: $gradleViolations", gradleViolations.isEmpty())
    }

    @Test
    fun legacyStateAndServiceLocatorAreForbidden() {
        val forbidden = listOf("LiveData", "RxJava", "GlobalContext.get()")
        val violations =
            sourceFiles()
                .flatMap { file -> forbidden.filter { it in file.readText() }.map { "${file.relativePath()}:$it" } }

        assertTrue("Legacy state or service locator: $violations", violations.isEmpty())
    }

    @Test
    fun featuresDoNotDependOnEachOtherOrCoreData() {
        val violations =
            gradleFiles()
                .filter { it.path.contains("/feature/") }
                .flatMap { file ->
                    file
                        .readText()
                        .lines()
                        .filter {
                            it.contains("project(\":feature:") || it.contains("project(\":core:data\")")
                        }.map { "${file.relativePath()}:${it.trim()}" }
                }

        assertTrue("Feature layer violations: $violations", violations.isEmpty())
    }

    @Test
    fun designSystemDoesNotDependOnDomainDataOrFeature() {
        val violations =
            gradleFiles()
                .filter { it.path.contains("/core/designsystem/") }
                .flatMap { file ->
                    file
                        .readText()
                        .lines()
                        .filter {
                            it.contains("project(\":core:domain\")") ||
                                it.contains("project(\":core:data\")") ||
                                it.contains("project(\":feature:")
                        }.map { "${file.relativePath()}:${it.trim()}" }
                }

        assertTrue("Design system layer violations: $violations", violations.isEmpty())
    }

    @Test
    fun versionCatalogContainsNoHardcodedVersionsInModuleGradleFiles() {
        val violations =
            gradleFiles()
                .filter {
                    it.path.contains("/core/") ||
                        it.path.contains("/feature/") ||
                        it.relativePath() == "app/build.gradle.kts"
                }.filter { Regex("""version\s*=\s*"[0-9]""").containsMatchIn(it.readText()) }
                .map { it.relativePath() }

        assertTrue("Hardcoded versions: $violations", violations.isEmpty())
    }

    @Test
    fun navKeysAreSerializable() {
        val routes = sourceFiles().filter { it.name.endsWith("Route.kt") }
        assertTrue("No NavKey routes found", routes.isNotEmpty())
        routes.forEach { route ->
            val text = route.readText()
            assertTrue("${route.relativePath()} missing NavKey", text.contains(": NavKey"))
            assertTrue("${route.relativePath()} missing @Serializable", text.contains("@Serializable"))
        }
    }

    private fun rootDir(): File {
        var dir = File(".").absoluteFile
        while (!File(dir, "settings.gradle.kts").exists()) {
            dir = dir.parentFile ?: error("Root project not found")
        }
        return dir
    }

    private fun sourceFiles(): List<File> =
        listOf("app", "core", "feature")
            .flatMap { root ->
                File(rootDir(), root)
                    .walkTopDown()
                    .filter { it.isFile && it.extension == "kt" }
            }.filter { it.path.contains("/src/main/java/") && !it.path.contains("/build/") }

    private fun gradleFiles(): List<File> =
        rootDir()
            .walkTopDown()
            .filter {
                it.isFile && it.name == "build.gradle.kts" && !it.path.contains("/build/")
            }.toList()

    private fun File.relativePath(): String = relativeTo(rootDir()).path
}
