package ru.stepan.reddit.usercourses.main

import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient
import kotlin.time.Instant

@Serializable
data class UserCoursesState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    @Transient
    val courses: List<UserCourseVO> = listOf(),
    val error: UserCoursesError? = null,
    val nextPage: Int? = 1
)

enum class UserCoursesError {
    UNKNOWN,
    NETWORK
}

data class UserCourseVO(
    val id: Long,
    val userCourseId: Long,
    val lastViewed: Instant,
    val canBeReviewed: Boolean,
    val title: String,
    val author: String,
    val isPinned: Boolean,
    val isArchived: Boolean,
    val progressString: String,
    val progress: Float,
    val cover: String,
    val isFavorite: Boolean,
    val isEnabled: Boolean
)
