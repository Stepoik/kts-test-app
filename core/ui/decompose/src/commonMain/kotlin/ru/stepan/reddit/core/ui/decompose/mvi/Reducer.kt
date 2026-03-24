package ru.stepan.reddit.core.ui.decompose.mvi

interface Reducer<S, A> {
    fun reduce(state: S, action: A): S
}