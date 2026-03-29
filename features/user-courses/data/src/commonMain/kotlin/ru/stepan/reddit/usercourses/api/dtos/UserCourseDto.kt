package ru.stepan.reddit.usercourses.api.dtos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant

@Serializable
data class UserCourseDto(
    @SerialName("id")
    val id: Long,
    @SerialName("course")
    val course: Long,
    @SerialName("is_archived")
    val isArchived: Boolean,
    @SerialName("is_favorite")
    val isFavorite: Boolean,
    @SerialName("is_pinned")
    val isPinned: Boolean,
    @SerialName("last_viewed")
    val lastViewed: Instant,
    @SerialName("can_be_reviewed")
    val canBeReviewed: Boolean
)
