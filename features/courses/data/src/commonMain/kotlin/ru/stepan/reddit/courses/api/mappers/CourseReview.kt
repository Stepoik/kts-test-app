package ru.stepan.reddit.courses.api.mappers

import ru.stepan.reddit.courses.api.dtos.CourseReviewSummariesDto
import ru.stepan.reddit.courses.api.models.Review
import ru.stepan.reddit.database.entities.ReviewEntity

fun CourseReviewSummariesDto.toDomain(): Review {
    return Review(
        id = id,
        average = average,
        count = count
    )
}

fun CourseReviewSummariesDto.toEntity(): ReviewEntity {
    return ReviewEntity(
        id = id,
        average = average,
        count = count
    )
}

fun ReviewEntity.toDomain(): Review {
    return Review(
        id = id,
        average = average,
        count = count
    )
}