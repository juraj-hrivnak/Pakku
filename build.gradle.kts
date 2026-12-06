plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kotlin.power.assert) apply false
    alias(libs.plugins.dokka) apply false
}

group = "teksturepako.pakku"
version = "1.6.0"

tasks.register("printVersion") {
    "Prints version to stdout for CI".let {
        description = it
        notCompatibleWithConfigurationCache(it)
    }
    doLast {
        println(version)
    }
}
