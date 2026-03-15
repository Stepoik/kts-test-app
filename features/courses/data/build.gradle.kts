plugins {
    id("multiplatform")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.database)

            api(projects.features.courses.api)
            api(projects.core.data)

            implementation(libs.koin.core)
        }
    }
}