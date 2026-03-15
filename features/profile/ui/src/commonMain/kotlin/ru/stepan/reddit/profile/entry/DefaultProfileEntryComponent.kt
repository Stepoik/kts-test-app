package ru.stepan.reddit.profile.entry

import androidx.compose.runtime.Composable
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import org.koin.core.component.KoinComponent
import org.koin.core.parameter.parametersOf
import ru.stepan.reddit.profile.main.MainProfileComponent
import ru.stepan.reddit.profile.main.ProfileScreen

class DefaultProfileEntryComponent(
    componentContext: ComponentContext,
    profileComponentFactory: MainProfileComponent.Factory
) : ProfileEntryComponent(componentContext) {
    private val profileComponent =
        profileComponentFactory.create(componentContext.childContext("profile"))

    @Composable
    override fun Render() {
        ProfileScreen(profileComponent)
    }

    class Factory : ProfileEntryComponent.Factory, KoinComponent {
        override fun create(componentContext: ComponentContext): ProfileEntryComponent {
            return getKoin().get { parametersOf(componentContext) }
        }
    }
}