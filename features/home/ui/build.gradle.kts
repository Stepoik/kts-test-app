plugins {
    id("multiplatform-ui")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.features.home.entry)
            implementation(projects.features.recommendations.entry)
            implementation(projects.features.search.entry)
            implementation(projects.features.courseDetails.entry)
            implementation(projects.features.profile.entry)
            implementation(projects.features.userCourses.entry)
            implementation(projects.core.ui.compose)
            implementation(projects.uikit)

            implementation(libs.koin.core)
        }
    }
}