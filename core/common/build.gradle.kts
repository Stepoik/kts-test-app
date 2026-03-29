plugins {
    id("multiplatform")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.datetime)
            api(libs.aakira.napier)
        }
    }
}