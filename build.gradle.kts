import kotlinx.benchmark.gradle.BenchmarkConfiguration

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.allopen)
    alias(libs.plugins.kotlinx.benchmark)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.aoc.inputs.downloader)
}

repositories {
    mavenCentral()
}

allOpen {
    annotation("org.openjdk.jmh.annotations.State")
}

val benchmarksSourceSet = sourceSets.create("benchmarks") {
    dependencies {
        implementation(libs.kotlinx.benchmark.runtime)
    }
}

kotlin {
    jvmToolchain(25)
    target {
        compilations["benchmarks"].associateWith(compilations["main"])
    }
}

downloadAocInputs {
    aocYear = 2026
    daysInAoc = 12
    sessionCookie { projectDir.resolve("secrets/session-cookie.txt").readText() }
}

benchmark {
    targets.register("benchmarks")
    configurations {
        benchmarksSourceSet.kotlin.asSequence()
            .filter { it.extension == "kt" }
            .forEach { file -> registerBenchmarkTasks(file.nameWithoutExtension) }
    }
}

tasks.named { "BenchmarksSourceSet" in it }.configureEach {
    enabled = false
}

fun NamedDomainObjectContainerScope<BenchmarkConfiguration>.registerBenchmarkTasks(fileName: String) {
    val trimmedName = fileName.replaceFirstChar { it.lowercaseChar() }.substringBefore("Benchmark")
    val includePattern = ".*$fileName.*"

    register("${trimmedName}Standard") {
        include(includePattern)
        warmups = 5
        iterations = 5
        iterationTime = 5
        iterationTimeUnit = "sec"
        mode = "avgt"
        outputTimeUnit = "ms"
    }
    register("${trimmedName}Fast") {
        include(includePattern)
        warmups = 20
        iterations = 5
        iterationTime = 500
        iterationTimeUnit = "ms"
        mode = "avgt"
        outputTimeUnit = "ms"
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
}