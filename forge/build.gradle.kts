import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FORGE
}

sourceSets.main {
    resources.srcDir("src/generated")
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val jei = providers.gradleProperty("jei_version").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")
    implementation("net.sf.jopt-simple:jopt-simple:5.0.4") { version { strictly("5.0.4") } }

    implementation("net.xstopho.resourcelibrary:resourcelibrary-forge:$resourceLibrary")

    // Runtime Mods
    runtimeOnly("maven.modrinth:jei:$jei-forge")
}

tasks.processResources {
    exclude("resourcepacks")
}
