package ru.stepan.reddit.usercourses.api.models

import ru.stepan.reddit.courses.api.models.Course
import ru.stepan.reddit.courses.api.models.User

data class FullUserCourse(
    val userCourse: UserCourse,
    val course: Course,
    val progress: CourseProgress?,
    val author: User
)
