package ru.stepan.reddit.courses.api.datasources

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.core.data.network.listParameters
import ru.stepan.reddit.core.data.network.models.nextPage
import ru.stepan.reddit.courses.api.dtos.GetCoursesResponse
import ru.stepan.reddit.courses.api.dtos.GetRecommendationsResponse
import ru.stepan.reddit.courses.api.dtos.SearchResultsResponse
import ru.stepan.reddit.courses.api.mappers.toDomain
import ru.stepan.reddit.courses.api.models.Course
import ru.stepan.reddit.courses.api.models.CoursePage

class CoursesKtorDataSource(
    private val httpClient: HttpClient
) {
    suspend fun getRecommendations(page: Int): Result<GetRecommendationsResponse> = coroutinesRunCatching {
        httpClient.get("course-recommendations").body<GetRecommendationsResponse>()
    }

    suspend fun findCourses(
        query: String,
        page: Int
    ): Result<SearchResultsResponse> = coroutinesRunCatching {
        httpClient.get("search-results") {
            parameter(
                "order",
                "conversion_rate__none,rating__none,quality__none,paid_weight__none,search_boost__none"
            )
            parameter("is_popular", true)
            parameter("is_public", true)
            parameter("query", query)
            parameter("page", page)
            parameter("type", "course")
        }.body<SearchResultsResponse>()
    }

    suspend fun getCoursesByIds(ids: List<Long>): Result<GetCoursesResponse> {
        return coroutinesRunCatching {
            httpClient.get("courses") {
                listParameters("ids[]", ids)
            }.body<GetCoursesResponse>()
        }
    }
}