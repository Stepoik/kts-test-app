package ru.stepan.reddit.usercourses.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.core.data.network.models.nextPage
import ru.stepan.reddit.usercourses.api.dtos.GetUserCoursesResponse
import ru.stepan.reddit.usercourses.api.dtos.UpdateUserCourseRequest
import ru.stepan.reddit.usercourses.api.mappers.toDomain
import ru.stepan.reddit.usercourses.api.mappers.toUpdatedUserCourse
import ru.stepan.reddit.usercourses.api.models.UserCourse
import ru.stepan.reddit.usercourses.api.models.UserCoursesPage

class UserCoursesRepositoryImpl(
    private val httpClient: HttpClient
) : UserCoursesRepository {
    override suspend fun getCourses(page: Int): Result<UserCoursesPage> {
        return coroutinesRunCatching {
            val body = httpClient.get("user-courses") {
                parameter("page", page)
                parameter("order", "-pinned")
            }.body<GetUserCoursesResponse>()
            val courses = body.userCourses.map { it.toDomain() }
            UserCoursesPage(courses = courses, nextPage = body.meta.nextPage)
        }
    }

    override suspend fun updateUserCourse(course: UserCourse): Result<Unit> {
        return coroutinesRunCatching {
            httpClient.put("user-courses/${course.id}") {
                setBody(UpdateUserCourseRequest(course.toUpdatedUserCourse()))
            }
        }
    }
}