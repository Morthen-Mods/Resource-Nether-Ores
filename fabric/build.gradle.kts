import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

sourceSets.main {
    resources.srcDir("src/generated")
}

val resourceLibrary = providers.gradleProperty("resource_library").get()
val minecraft = providers.gradleProperty("minecraft_version").get()
val emi = providers.gradleProperty("emi_version").get()
val modMenu = providers.gradleProperty("mod_menu_version").get()

dependencies {
    implementation("org.jetbrains:annotations:24.1.0")

    multiImplementation("net.xstopho.resourcelibrary:resourcelibrary-fabric:$resourceLibrary")

    // Runtime Mods
    multiRuntimeOnly("maven.modrinth:emi:$emi+$minecraft+fabric")
    multiRuntimeOnly("maven.modrinth:modmenu:$modMenu")
}
