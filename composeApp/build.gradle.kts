@file:OptIn(ExperimentalComposeLibrary::class)

import org.jetbrains.compose.ExperimentalComposeLibrary
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

import java.util.Properties

abstract class GenerateTokenProperties : DefaultTask() {
    @get:InputFile
    abstract val inputFile: RegularFileProperty

    @get:OutputFile
    abstract val outputFile: RegularFileProperty

    @TaskAction
    fun taskAction() {
        val localProperties = Properties()
        inputFile.get().asFile.inputStream().use { localProperties.load(it) }
        val token = localProperties.getProperty("GITHUB_API_TOKEN") ?: ""
        val props = Properties()
        props["GITHUB_API_TOKEN"] = token
        outputFile.get().asFile.writer().use { props.store(it, null) }
    }
}

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    jvm()

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            implementation(libs.moko.mvvm.core)
            implementation(libs.moko.mvvm.flow)
            implementation(libs.moko.mvvm.compose)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.ktor.client.mock)
            implementation(compose.uiTest)
        }
        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutinesSwing)
            implementation(libs.ktor.client.cio)
            implementation(libs.logback.classic)
        }
        jvmTest.dependencies {
            implementation(compose.uiTest)
            implementation(compose.desktop.uiTestJUnit4)
        }
    }
}

// Add or modify existing tasks of type Test
tasks.withType<Test>().configureEach {
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

compose.desktop {
    application {
        mainClass = "com.roque.rueda.kmpgitdashboard.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.roque.rueda.kmpgitdashboard"
            packageVersion = "1.0.0"
        }
    }
}

val generateTokenProperties by tasks.register<GenerateTokenProperties>("generateTokenProperties") {
    inputFile.set(project.rootProject.file("local.properties"))
    outputFile.set(layout.buildDirectory.file("generated/properties/config.properties"))
}

tasks.withType<org.gradle.language.jvm.tasks.ProcessResources>().named("jvmProcessResources") {
    from(generateTokenProperties.outputFile) {
        into("")
    }
}
