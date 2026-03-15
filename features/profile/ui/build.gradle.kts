plugins {
    id("multiplatform-ui")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.features.profile.entry)
            implementation(projects.features.profile.api)
            implementation(projects.core.data)

            implementation(projects.core.ui.compose)
            implementation(projects.core.ui.decompose)
            implementation(projects.uikit)

            implementation(libs.koin.core)
            implementation(libs.coil.compose)
            implementation(libs.coil.svg)
        }
    }
}