package ru.stepan.reddit.usercourses.api.dtos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class UpdateUserCourseRequest(
    val userCourse: UpdatedUserCourse
)

@Serializable
data class UpdatedUserCourse(
    @SerialName("can_be_reviewed")
    val canBeReviewed: Boolean,
    @SerialName("course")
    val course: String,
    @SerialName("is_archived")
    val isArchived: Boolean,
    @SerialName("is_favorite")
    val isFavorite: Boolean,
    @SerialName("is_pinned")
    val isPinned: Boolean,
    @SerialName("last_viewed")
    val lastViewed: Instant
)
