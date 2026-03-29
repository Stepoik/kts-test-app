package ru.stepan.reddit.usercourses.api.models

data class FullUserCoursePage(
    val courses: List<FullUserCourse>,
    val nextPage: Int?
)
