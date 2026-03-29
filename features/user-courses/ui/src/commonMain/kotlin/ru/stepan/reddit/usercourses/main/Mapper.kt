package ru.stepan.reddit.usercourses.main

import ru.stepan.reddit.core.api.NetworkError
import ru.stepan.reddit.usercourses.api.models.FullUserCourse
import ru.stepan.reddit.usercourses.api.models.UserCourse

fun FullUserCourse.toVO(): UserCourseVO {
    return UserCourseVO(
        id = course.id,
        title = course.title,
        author = author.fullName,
        isPinned = userCourse.isPinned,
        isArchived = userCourse.isArchived,
        progressString = "${progress?.score ?: 0}/${progress?.cost ?: 0}",
        progress = progress?.let { it.score.toFloat() / it.cost } ?: 1f,
        cover = course.cover,
        isEnabled = course.isEnabled,
        userCourseId = userCourse.id,
        lastViewed = userCourse.lastViewed,
        canBeReviewed = userCourse.canBeReviewed,
        isFavorite = userCourse.isFavorite
    )
}

fun Throwable.toUserCoursesError(): UserCoursesError {
    return when (this) {
        is NetworkError -> UserCoursesError.NETWORK
        else -> UserCoursesError.UNKNOWN
    }
}

fun UserCourseVO.toUserCourse(): UserCourse {
    return UserCourse(
        id = userCourseId,
        course = id,
        canBeReviewed = canBeReviewed,
        isPinned = isPinned,
        isArchived = isArchived,
        lastViewed = lastViewed,
        isFavorite = isFavorite
    )
}