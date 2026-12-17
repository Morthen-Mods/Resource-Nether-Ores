import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.NEOFORGE
}

sourceSets.main {
    resources.srcDir("src/generated")
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val minecraft = providers.gradleProperty("minecraft_version").get()
val emi = providers.gradleProperty("emi_version").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    implementation("net.xstopho.resourcelibrary:resourcelibrary-neoforge:$resourceLibrary")

    // Runtime Mods
    runtimeOnly("maven.modrinth:emi:$emi+$minecraft+neoforge")
}
