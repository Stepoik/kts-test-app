package ru.stepan.reddit.courses.api.datasources

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.core.data.network.listParameters
import ru.stepan.reddit.courses.api.dtos.GetCourseReviewResponse

class ReviewKtorDataSource(
    private val httpClient: HttpClient,
) {
    suspend fun getCourseReviews(ids: List<Long>): Result<GetCourseReviewResponse> {
        return coroutinesRunCatching {
            httpClient.get("course-review-summaries") {
                listParameters("ids[]", ids)
            }.body<GetCourseReviewResponse>()
        }
    }
}