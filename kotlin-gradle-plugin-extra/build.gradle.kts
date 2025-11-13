plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
}

group = "dev.toolkt.gradlePlugins"
version = "0.0.1"

dependencies {
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.kotlin.gradle.plugin.api)
}

gradlePlugin {
    plugins {
        create("kotlinExtraPlugin") {
            id = "dev.toolkt.kotlin.extra"
            implementationClass = "dev.toolkt.gradlePlugins.kotlinExtra.KotlinExtraPlugin"
        }
    }
}
