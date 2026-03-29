import gradle.kotlin.dsl.accessors._3b9ce51b036c2292c50faa9ea07a89f0.detekt
import org.gradle.api.Project

fun Project.configureDetekt() {
    detekt {
        buildUponDefaultConfig = true
        allRules = false
        parallel = true
        baseline = file("$projectDir/config/detekt-baseline.xml")
        config.setFrom(files("$rootDir/config/detekt.yml"))
        source.setFrom(
            "src/commonMain/kotlin",
            "src/androidMain/kotlin",
            "src/iosMain/kotlin",
            "src/main/kotlin",
        )
    }
}