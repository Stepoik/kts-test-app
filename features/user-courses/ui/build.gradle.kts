plugins {
    id("multiplatform-ui")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.features.userCourses.api)
            implementation(projects.features.userCourses.entry)
            implementation(projects.features.userCourses.domain)
            implementation(projects.core.ui.compose)
            implementation(projects.uikit)

            implementation(libs.koin.core)
            implementation(libs.coil.compose)
        }
    }
}