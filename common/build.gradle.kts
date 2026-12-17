import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.COMMON
}

val resourceLibrary = providers.gradleProperty("resource_library").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    compileOnly("org.spongepowered:mixin:0.8.5")

    implementation("net.xstopho.resourcelibrary:resourcelibrary-common:$resourceLibrary")
}
