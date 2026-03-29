package ru.stepan.reddit.profile.main

import com.arkivanov.decompose.ComponentContext
import io.github.aakira.napier.Napier
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.parameter.parametersOf
import ru.stepan.reddit.core.data.network.StepikOAuthClientFactory
import ru.stepan.reddit.core.ui.decompose.BaseScreenComponent
import ru.stepan.reddit.profile.api.ProfileRepository

class DefaultMainProfileComponent(
    componentContext: ComponentContext,
    private val profileRepository: ProfileRepository,
    private val stepikOAuthClientFactory: StepikOAuthClientFactory
) : MainProfileComponent, BaseScreenComponent<ProfileScreenState, Unit>(
    componentContext = componentContext,
    initialState = ProfileScreenState.Idle(),
    serializer = ProfileScreenState.serializer()
) {
    init {
        onRefresh()
    }

    override fun onLogout() {
        componentScope.launch {
            stepikOAuthClientFactory.getOrCreate().resetTokens()
        }
    }

    override fun onRefresh() {
        val state = state.value
        if (state is ProfileScreenState.Loading) return

        updateState { ProfileScreenState.Loading() }
        componentScope.launch {
            profileRepository.getProfile().onSuccess { profile ->
                updateState { profile.toScreenState() }
            }.onFailure {
                Napier.e(it.message.orEmpty(), it)
                updateState { ProfileScreenState.Error() }
            }
        }
    }

    class Factory : MainProfileComponent.Factory, KoinComponent {
        override fun create(componentContext: ComponentContext): MainProfileComponent {
            return getKoin().get { parametersOf(componentContext) }
        }
    }
}