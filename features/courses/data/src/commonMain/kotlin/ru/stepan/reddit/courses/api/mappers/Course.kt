package ru.stepan.reddit.courses.api.mappers

import ru.stepan.reddit.courses.api.dtos.CourseDto
import ru.stepan.reddit.courses.api.models.Course
import ru.stepan.reddit.database.entities.CourseEntity

private const val LISTS_SEPARATOR = ";;;"

fun CourseDto.toDomain(): Course {
    return Course(
        id = id,
        title = title,
        summary = summary,
        description = description,
        cover = cover,
        owner = owner,
        authors = authors,
        reviewId = reviewId,
        isInWishlist = isInWishlist,
        displayPrice = displayPrice,
        displayDiscountPrice = displayPromoPrice,
        learnersCount = learnersCount,
        timeToCompleteSeconds = timeToComplete,
        withCertificate = withCertificate,
        acquiredSkills = acquiredSkills,
        progress = progress,
        isEnabled = isEnabled
    )
}

fun CourseEntity.toDomain(): Course {
    return Course(
        id = id,
        title = title,
        summary = summary,
        description = description,
        cover = cover,
        owner = owner,
        authors = authors.split(LISTS_SEPARATOR).map { it.toLong() },
        reviewId = reviewId,
        isInWishlist = isInWishlist,
        displayPrice = displayPrice,
        displayDiscountPrice = displayDiscountPrice,
        learnersCount = learnersCount,
        timeToCompleteSeconds = timeToCompleteSeconds,
        withCertificate = withCertificate,
        acquiredSkills = acquiredSkills.split(LISTS_SEPARATOR),
        progress = progress,
        isEnabled = isEnabled
    )
}

fun CourseDto.toEntity(): CourseEntity {
    return CourseEntity(
        id = id,
        title = title,
        summary = summary,
        description = description,
        cover = cover,
        owner = owner,
        authors = authors.joinToString(LISTS_SEPARATOR),
        reviewId = reviewId,
        isInWishlist = isInWishlist,
        displayPrice = displayPrice,
        displayDiscountPrice = displayPromoPrice,
        learnersCount = learnersCount,
        timeToCompleteSeconds = timeToComplete,
        withCertificate = withCertificate,
        acquiredSkills = acquiredSkills.joinToString(LISTS_SEPARATOR),
        progress = progress,
        isEnabled = isEnabled
    )
}
