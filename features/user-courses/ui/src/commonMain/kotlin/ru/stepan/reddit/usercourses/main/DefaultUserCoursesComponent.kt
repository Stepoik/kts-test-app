package ru.stepan.reddit.usercourses.main

import com.arkivanov.decompose.ComponentContext
import io.github.aakira.napier.Napier
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.parameter.parametersOf
import ru.stepan.reddit.core.ui.decompose.mvi.ActionMapper
import ru.stepan.reddit.core.ui.decompose.mvi.BaseMVIScreenComponent
import ru.stepan.reddit.usercourses.api.UserCoursesRepository
import ru.stepan.reddit.usercourses.domain.GetFullUserCoursesUseCase

class DefaultUserCoursesComponent(
    componentContext: ComponentContext,
    private val getFullUserCoursesUseCase: GetFullUserCoursesUseCase,
    private val userCoursesRepository: UserCoursesRepository
) : UserCoursesComponent,
    BaseMVIScreenComponent<UserCoursesState, Unit, UserCoursesAction, InternalUserCoursesAction>(
        componentContext,
        initialState = UserCoursesState(),
        serializer = UserCoursesState.serializer(),
        reducer = UserCoursesReducer(),
        actionMapper = UserCoursesActionMapper()
    ) {

    init {
        sendAction(UserCoursesAction.LoadNext())
    }

    override suspend fun onAction(action: InternalUserCoursesAction) {
        when (action) {
            is InternalUserCoursesAction.ContinueClicked -> updateState {
                reducer.reduce(it, action)
            }

            is InternalUserCoursesAction.DropCourse -> updateState { reducer.reduce(it, action) }
            is InternalUserCoursesAction.PinClicked -> onPinCourseClicked(action)
            is InternalUserCoursesAction.Refresh -> {
                val state = state.value
                if (state.isRefreshing) return

                updateState { reducer.reduce(it, action) }
                refresh()
            }

            is InternalUserCoursesAction.LoadNext -> {
                val state = state.value
                if (state.isLoading || state.isRefreshing || state.nextPage == null) return

                updateState { reducer.reduce(it, action) }
                loadNext(state.nextPage)
            }

            is InternalUserCoursesAction.CoursesLoaded -> updateState { reducer.reduce(it, action) }
            is InternalUserCoursesAction.CoursesLoadingError -> updateState {
                reducer.reduce(it, action)
            }
        }
    }

    private fun refresh() {
        componentScope.launch {
            getFullUserCoursesUseCase.execute(1)
                .onSuccess {
                    val action = InternalUserCoursesAction.CoursesLoaded(it, forceLoad = true)
                    sendInternalAction(action)
                }.onFailure {
                    Napier.e(it.message.orEmpty(), it)
                    val action = InternalUserCoursesAction.CoursesLoadingError(it, forceLoad = true)
                    sendInternalAction(action)
                }
        }
    }

    private fun loadNext(nextPage: Int) {
        componentScope.launch {
            getFullUserCoursesUseCase.execute(nextPage)
                .onSuccess {
                    val action = InternalUserCoursesAction.CoursesLoaded(it, forceLoad = false)
                    sendInternalAction(action)
                }.onFailure {
                    Napier.e(it.message.orEmpty(), it)
                    val action = InternalUserCoursesAction.CoursesLoadingError(it, forceLoad = false)
                    sendInternalAction(action)
                }
        }
    }

    private fun onPinCourseClicked(action: InternalUserCoursesAction.PinClicked) {
        updateState { reducer.reduce(it, action) }
        val updatedCourse = state.value.courses.first { it.id == action.id }
        componentScope.launch {
            userCoursesRepository.updateUserCourse(updatedCourse.toUserCourse())
        }
    }

    override fun onSaveState(state: UserCoursesState): UserCoursesState {
        return state.copy(isRefreshing = false, isLoading = false)
    }

    class Factory : UserCoursesComponent.Factory, KoinComponent {
        override fun create(componentContext: ComponentContext): UserCoursesComponent {
            return getKoin().get { parametersOf(componentContext) }
        }
    }
}

private class UserCoursesActionMapper : ActionMapper<UserCoursesAction, InternalUserCoursesAction> {
    override fun invoke(action: UserCoursesAction): InternalUserCoursesAction {
        return when (action) {
            is UserCoursesAction.DropCourse -> InternalUserCoursesAction.DropCourse(action.id)
            is UserCoursesAction.PinClicked -> InternalUserCoursesAction.PinClicked(action.id)
            is UserCoursesAction.ContinueClicked -> InternalUserCoursesAction.ContinueClicked(action.id)
            is UserCoursesAction.Refresh -> InternalUserCoursesAction.Refresh()
            is UserCoursesAction.LoadNext -> InternalUserCoursesAction.LoadNext()
        }
    }
}