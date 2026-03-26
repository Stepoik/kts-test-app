package ru.stepan.reddit.profile

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import ru.stepan.reddit.profile.entry.DefaultProfileEntryComponent
import ru.stepan.reddit.profile.entry.ProfileEntryComponent
import ru.stepan.reddit.profile.main.DefaultMainProfileComponent
import ru.stepan.reddit.profile.main.MainProfileComponent

val profileUiModule = module {
    factoryOf(::DefaultMainProfileComponent) bind MainProfileComponent::class
    factory<MainProfileComponent.Factory> { DefaultMainProfileComponent.Factory() }

    factoryOf(::DefaultProfileEntryComponent) bind ProfileEntryComponent::class
    factory<ProfileEntryComponent.Factory> { DefaultProfileEntryComponent.Factory() }
}