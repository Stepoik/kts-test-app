package ru.stepan.reddit.usercourses.entry

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import org.koin.core.component.KoinComponent
import org.koin.core.parameter.parameterSetOf
import ru.stepan.reddit.usercourses.main.UserCoursesComponent
import ru.stepan.reddit.usercourses.main.composable.UserCoursesScreen

class DefaultUserCoursesEntryComponent(
    componentContext: ComponentContext,
    userCoursesComponentFactory: UserCoursesComponent.Factory
) : UserCoursesEntryComponent(componentContext) {
    private val userCoursesComponent =
        userCoursesComponentFactory.create(componentContext.childContext("user-courses"))

    @Composable
    override fun Render() {
        UserCoursesScreen(userCoursesComponent)
    }

    class Factory : UserCoursesEntryComponent.Factory, KoinComponent {
        override fun create(componentContext: ComponentContext): UserCoursesEntryComponent {
            return getKoin().get { parameterSetOf(componentContext) }
        }
    }
}