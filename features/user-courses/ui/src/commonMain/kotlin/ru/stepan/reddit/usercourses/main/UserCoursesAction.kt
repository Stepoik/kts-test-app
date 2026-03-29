package ru.stepan.reddit.usercourses.main

sealed class UserCoursesAction {
    data class PinClicked(val id: Long): UserCoursesAction()
    data class ContinueClicked(val id: Long): UserCoursesAction()
    data class DropCourse(val id: Long): UserCoursesAction()
    class Refresh : UserCoursesAction()
    class LoadNext : UserCoursesAction()
}