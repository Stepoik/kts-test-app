package ru.stepan.reddit.usercourses.main

import ru.stepan.reddit.core.ui.decompose.mvi.Reducer

class UserCoursesReducer : Reducer<UserCoursesState, InternalUserCoursesAction> {
    override fun reduce(
        state: UserCoursesState,
        action: InternalUserCoursesAction
    ): UserCoursesState {
        return when (action) {
            is InternalUserCoursesAction.PinClicked -> onPinClicked(state, action)
            is InternalUserCoursesAction.DropCourse -> state
            is InternalUserCoursesAction.ContinueClicked -> state
            is InternalUserCoursesAction.Refresh -> state.copy(isRefreshing = true, error = null)
            is InternalUserCoursesAction.LoadNext -> state.copy(isLoading = true, error = null)
            is InternalUserCoursesAction.CoursesLoaded -> onCoursesLoaded(state, action)
            is InternalUserCoursesAction.CoursesLoadingError -> onCoursesLoadingError(state, action)
        }
    }

    private fun onCoursesLoaded(
        state: UserCoursesState,
        action: InternalUserCoursesAction.CoursesLoaded
    ): UserCoursesState {
        val courses = if (action.forceLoad) action.courses.courses.map { it.toVO() }
        else state.courses + action.courses.courses.map { it.toVO() }

        val sortedCourses = courses.sortedBy { !it.isPinned }
        return state.copy(
            isLoading = false,
            isRefreshing = false,
            courses = sortedCourses,
            nextPage = action.courses.nextPage
        )
    }

    private fun onCoursesLoadingError(
        state: UserCoursesState,
        action: InternalUserCoursesAction.CoursesLoadingError
    ): UserCoursesState {
        val courses = if (action.forceLoad) emptyList() else state.courses
        return state.copy(
            isRefreshing = false,
            isLoading = false,
            error = action.error.toUserCoursesError(),
            courses = courses
        )
    }

    private fun onPinClicked(
        state: UserCoursesState,
        action: InternalUserCoursesAction.PinClicked
    ): UserCoursesState {
        val courses = state.courses
            .map { if (it.id == action.id) it.copy(isPinned = !it.isPinned) else it }
            .sortedBy { !it.isPinned }
        return state.copy(courses = courses)
    }
}