plugins {
    `kotlin-dsl`
}

group = "dev.toolkt.gradlePlugins"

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
