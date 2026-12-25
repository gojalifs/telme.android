// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.roborazzi) apply false
}

subprojects {
    apply(plugin = "jacoco")

    plugins.withId("com.android.application") {
        extensions.configure<com.android.build.api.dsl.ApplicationExtension> {
            buildTypes.getByName("debug") {
                enableUnitTestCoverage = true
            }
        }
    }
    plugins.withId("com.android.library") {
        extensions.configure<com.android.build.api.dsl.LibraryExtension> {
            buildTypes.getByName("debug") {
                enableUnitTestCoverage = true
            }
        }
    }

    tasks.withType<Test>().configureEach {
        extensions.configure<JacocoTaskExtension> {
            isIncludeNoLocationClasses = true
            excludes = listOf("jdk.internal.*")
        }
    }

    val coverageExcludes =
        listOf(
            "**/R.class",
            "**/R$*.class",
            "**/BuildConfig.*",
            "**/Manifest*.*",
            "**/*\$Companion*",
            "**/*_Impl*",
            "**/*\$serializer*",
            "**/*\$DefaultImpls*",
            "**/*Kt*",
            "**/*Route*",
            "**/*Activity*",
            "**/*Application*",
        )

    val registerCoverageVerification = {
        tasks.register<JacocoCoverageVerification>("jacocoCoverageVerification") {
            dependsOn("testDebugUnitTest")
            classDirectories.setFrom(
                fileTree(layout.buildDirectory.dir("intermediates/built_in_kotlinc/debug/compileDebugKotlin/classes")) {
                    exclude(coverageExcludes)
                },
            )
            executionData.setFrom(
                fileTree(layout.buildDirectory.dir("outputs/unit_test_code_coverage/debugUnitTest")) {
                    include("**/*.exec")
                },
            )
            violationRules {
                rule {
                    limit {
                        counter = "LINE"
                        value = "COVEREDRATIO"
                        minimum = "1.00".toBigDecimal()
                    }
                }
            }
        }
    }
    plugins.withId("com.android.application") { registerCoverageVerification() }
    plugins.withId("com.android.library") { registerCoverageVerification() }

    plugins.withId("dev.detekt") {
        extensions.configure<dev.detekt.gradle.extensions.DetektExtension> {
            buildUponDefaultConfig.set(true)
            config.setFrom(files("$rootDir/config/detekt/detekt.yml"))
        }
        tasks.withType<dev.detekt.gradle.Detekt>().configureEach {
            jvmTarget.set("11")
        }
    }
}