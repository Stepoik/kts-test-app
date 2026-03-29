package ru.stepan.reddit.usercourses.api.mappers

import ru.stepan.reddit.usercourses.api.dtos.UpdatedUserCourse
import ru.stepan.reddit.usercourses.api.dtos.UserCourseDto
import ru.stepan.reddit.usercourses.api.models.UserCourse

fun UserCourseDto.toDomain(): UserCourse {
    return UserCourse(
        id = id,
        course = course,
        isPinned = isPinned,
        isFavorite = isFavorite,
        isArchived = isArchived,
        canBeReviewed = canBeReviewed,
        lastViewed = lastViewed
    )
}

fun UserCourse.toUpdatedUserCourse(): UpdatedUserCourse {
    return UpdatedUserCourse(
        course = course.toString(),
        isPinned = isPinned,
        isFavorite = isFavorite,
        isArchived = isArchived,
        canBeReviewed = canBeReviewed,
        lastViewed = lastViewed
    )
}