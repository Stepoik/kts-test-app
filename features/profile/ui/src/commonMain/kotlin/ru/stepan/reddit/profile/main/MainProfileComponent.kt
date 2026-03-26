package ru.stepan.reddit.profile.main

import com.arkivanov.decompose.ComponentContext
import ru.stepan.reddit.core.ui.decompose.ScreenComponent

interface MainProfileComponent : ScreenComponent<ProfileScreenState, Unit> {
    fun onLogout()

    fun onRefresh()

    interface Factory {
        fun create(componentContext: ComponentContext): MainProfileComponent
    }
}