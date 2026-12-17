import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

val resourcelibrary = providers.gradleProperty("resourcelibrary")
dependencies {
    implementation("com.terraformersmc:modmenu:18.0.0")
    implementation("net.morthen:resourcelibrary-fabric:${ resourcelibrary.get() }")
}