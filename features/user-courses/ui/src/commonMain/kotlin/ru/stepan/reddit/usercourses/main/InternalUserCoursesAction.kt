package ru.stepan.reddit.usercourses.main

import ru.stepan.reddit.usercourses.api.models.FullUserCoursePage

sealed class InternalUserCoursesAction {
    data class PinClicked(val id: Long): InternalUserCoursesAction()
    data class ContinueClicked(val id: Long): InternalUserCoursesAction()
    data class DropCourse(val id: Long): InternalUserCoursesAction()
    class Refresh : InternalUserCoursesAction()
    class LoadNext : InternalUserCoursesAction()

    data class CoursesLoaded(val courses: FullUserCoursePage, val forceLoad: Boolean) : InternalUserCoursesAction()
    data class CoursesLoadingError(val error: Throwable, val forceLoad: Boolean) : InternalUserCoursesAction()
}