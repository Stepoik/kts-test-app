package ru.stepan.reddit.core.ui.decompose.mvi

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.KSerializer
import ru.stepan.reddit.core.ui.decompose.BaseScreenComponent

abstract class BaseMVIScreenComponent<S : Any, E, A, IA>(
    componentContext: ComponentContext,
    initialState: S,
    serializer: KSerializer<S>,
    protected val reducer: Reducer<S, IA>,
    protected val actionMapper: ActionMapper<A, IA>
) : MVIScreenComponent<S, E, A>,
    BaseScreenComponent<S, E>(componentContext, initialState, serializer) {

    private val mutex = Mutex()

    override fun sendAction(action: A) {
        componentScope.launch(Dispatchers.Default) {
            mutex.withLock {
                onAction(actionMapper.invoke(action))
            }
        }
    }

    protected fun sendInternalAction(action: IA) {
        componentScope.launch(Dispatchers.Default) {
            mutex.withLock {
                onAction(action)
            }
        }
    }

    protected abstract suspend fun onAction(action: IA)
}

fun interface ActionMapper<A, IA> {
    fun invoke(action: A): IA
}