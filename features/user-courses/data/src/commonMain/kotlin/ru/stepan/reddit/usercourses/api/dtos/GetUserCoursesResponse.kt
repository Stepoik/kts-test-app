package ru.stepan.reddit.usercourses.api.dtos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.stepan.reddit.core.data.network.models.PageMeta

@Serializable
data class GetUserCoursesResponse(
    val meta: PageMeta,
    @SerialName("user-courses")
    val userCourses: List<UserCourseDto>
)
