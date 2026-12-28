// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    dependencies {
        // Minimum patched versions for transitive Android Gradle plugin dependencies.
        constraints {
            classpath(libs.build.guava)
            classpath(libs.build.commons.lang)
            classpath("org.bitbucket.b_c:jose4j:0.9.6")
            classpath(libs.build.bcpkix)
            classpath("org.jdom:jdom2:2.0.6.1")
        }
    }
}

plugins {
    alias (libs.plugins.android.application) apply false
    alias (libs.plugins.kotlin.android) apply false
    alias (libs.plugins.kotlin.compose) apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}
