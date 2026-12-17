import net.morthen.gradle.multiloader.api.Loader
import net.morthen.gradle.multiloader.conventions.loaderAttribute

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.DATAGEN
}

val resourcelibrary = providers.gradleProperty("resourcelibrary")
// The libraries are published for neoforge, without the attribute Gradle looks for a "datagen" variant
dependencies {
    implementation("net.morthen:resourcelibrary-neoforge:${ resourcelibrary.get() }") {
        attributes { attribute(loaderAttribute, "neoforge") }
    }
}
