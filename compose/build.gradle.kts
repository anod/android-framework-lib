plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.multiplatform.android.library)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    android {
        namespace = "info.anodsplace.compose"
        compileSdk {
            version = release(37) {
                minorApiLevel = 1
            }
        }
        minSdk = 31
    }

    sourceSets {
        androidMain {
            dependencies {
                implementation(project(":lib:applog"))
                implementation(project(":lib:ktx"))
                implementation(project(":lib:permissions"))
                implementation(project(":lib:graphics"))

                implementation(libs.androidx.activity)

                api(project.dependencies.platform(libs.androidx.compose.bom))

                api(libs.androidx.compose.foundation)
                api(libs.androidx.compose.ui)
                api(libs.androidx.compose.material3)
                api(libs.androidx.compose.material3.window.size)
                api(libs.androidx.compose.material.icons.core)
                api(libs.androidx.compose.material.icons.extended)

                api(libs.androidx.compose.ui.tooling.preview)

                api(libs.kotlinx.collections.immutable)
            }
        }
    }
}

dependencies {
    "androidRuntimeClasspath"(libs.androidx.compose.ui.tooling)
}