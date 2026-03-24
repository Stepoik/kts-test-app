package ru.stepan.reddit.usercourses.api.models

data class UserCoursesPage(
    val courses: List<UserCourse>,
    val nextPage: Int?
)
