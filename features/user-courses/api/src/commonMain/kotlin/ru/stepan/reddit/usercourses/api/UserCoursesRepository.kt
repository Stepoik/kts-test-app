package ru.stepan.reddit.usercourses.api

import ru.stepan.reddit.usercourses.api.models.UserCourse
import ru.stepan.reddit.usercourses.api.models.UserCoursesPage

interface UserCoursesRepository {
    suspend fun getCourses(page: Int): Result<UserCoursesPage>

    suspend fun updateUserCourse(course: UserCourse): Result<Unit>
}