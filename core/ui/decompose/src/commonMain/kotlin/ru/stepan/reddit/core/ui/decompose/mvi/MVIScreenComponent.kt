package ru.stepan.reddit.core.ui.decompose.mvi

import ru.stepan.reddit.core.ui.decompose.ScreenComponent

interface MVIScreenComponent<S, E, A> : ScreenComponent<S, E> {
    fun sendAction(action: A)
}