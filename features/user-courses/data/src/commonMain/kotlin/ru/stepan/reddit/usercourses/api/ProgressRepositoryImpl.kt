package ru.stepan.reddit.usercourses.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import ru.stepan.reddit.core.common.result.coroutinesRunCatching
import ru.stepan.reddit.core.data.network.listParameters
import ru.stepan.reddit.usercourses.api.dtos.GetProgressesResponse
import ru.stepan.reddit.usercourses.api.mappers.toDomain
import ru.stepan.reddit.usercourses.api.models.CourseProgress

class ProgressRepositoryImpl(
    private val httpClient: HttpClient
) : ProgressesRepository {
    override suspend fun getProgresses(ids: List<String>): Result<List<CourseProgress>> {
        return coroutinesRunCatching {
            httpClient.get("progresses") {
                listParameters("ids[]", ids)
            }.body<GetProgressesResponse>()
                .progresses
                .map { it.toDomain() }
        }
    }
}