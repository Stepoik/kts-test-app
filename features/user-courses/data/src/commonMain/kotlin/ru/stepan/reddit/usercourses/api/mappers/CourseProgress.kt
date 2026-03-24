package ru.stepan.reddit.usercourses.api.mappers

import ru.stepan.reddit.usercourses.api.dtos.ProgressDto
import ru.stepan.reddit.usercourses.api.models.CourseProgress

fun ProgressDto.toDomain(): CourseProgress {
    return CourseProgress(
        id = id,
        cost = cost,
        score = score.toInt()
    )
}