package ru.stepan.reddit.courses.api

import ru.stepan.reddit.courses.api.datasources.ReviewKtorDataSource
import ru.stepan.reddit.courses.api.mappers.toDomain
import ru.stepan.reddit.courses.api.mappers.toEntity
import ru.stepan.reddit.courses.api.models.Review
import ru.stepan.reddit.database.daos.ReviewsDao

class ReviewRepositoryImpl(
    private val ktorDataSource: ReviewKtorDataSource,
    private val reviewsDao: ReviewsDao
) : ReviewRepository {
    override suspend fun getReviews(ids: List<Long>, saveToCache: Boolean): Result<List<Review>> {
        val reviewsResult = ktorDataSource.getCourseReviews(ids)
        return reviewsResult.fold(
            onSuccess = { response ->
                val reviews = response.courseReviewSummaries

                if (saveToCache) {
                    val entities = reviews.map { it.toEntity() }
                    reviewsDao.clearAndUpsert(entities)
                }

                Result.success(reviews.map { it.toDomain() })
            },
            onFailure = { error ->
                val cached = reviewsDao.getReviewsByIds(ids)

                if (cached.isNotEmpty()) {
                    Result.success(cached.map { it.toDomain() })
                } else {
                    Result.failure(error)
                }
            }
        )
    }
}