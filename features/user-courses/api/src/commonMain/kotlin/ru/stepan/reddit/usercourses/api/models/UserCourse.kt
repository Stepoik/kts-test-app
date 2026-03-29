package ru.stepan.reddit.usercourses.api.models

import kotlin.time.Instant


data class UserCourse(
    val id: Long,
    val course: Long,
    val canBeReviewed: Boolean,
    val isArchived: Boolean,
    val isFavorite: Boolean,
    val isPinned: Boolean,
    val lastViewed: Instant
)